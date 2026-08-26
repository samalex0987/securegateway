package com.example.securegateway.services;

import com.example.securegateway.employee.Chat;
import com.example.securegateway.employee.Employee;
import com.example.securegateway.middleman.Chatrepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class Check {

    @PersistenceContext
    private EntityManager entityManager;

    @PostMapping("/check-login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session) {

        try {

            Employee employee = entityManager.createQuery(
                    "SELECT e FROM Employee e WHERE e.username = :username AND e.password = :password",
                    Employee.class
            )
            .setParameter("username", username)
            .setParameter("password", password)
            .getSingleResult();

            session.setAttribute("employeeName", employee.getUsername());
            session.setAttribute("role", employee.getRole());

            return "redirect:/admin";

        } catch (Exception e) {

            return "redirect:/login?error=true";
        }
    }

     @PostMapping("/create-user")
    public String createUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role) {

        Employee employee = new Employee();

        employee.setUsername(username);
        employee.setPassword(password);
        employee.setRole(role);

        entityManager.persist(employee);

        return "redirect:/admin";
    }

}
