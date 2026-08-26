package com.example.securegateway.ui;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.securegateway.employee.Employee;
    
@Controller
public class UI {

    @PersistenceContext
    private EntityManager entityManager;

    @GetMapping("/")
    public String Index() {
        return "index.html";
    }

    @GetMapping("/login")
    public String Login() {
        return "login.html";
    }
   

    @GetMapping("/create-user")
    public String CreateUser(Model model) {

        List<Employee> employees = entityManager
                .createQuery("SELECT e FROM Employee e", Employee.class)
                .getResultList();

        model.addAttribute("employees", employees);

        return "create.html";
    }

    @GetMapping("/admin")
    public String Admin(HttpSession session, Model model) {

        String name = (String) session.getAttribute("employeeName");

        if (name == null) {
            return "redirect:/login";
        }

        model.addAttribute("name", name);

        return "Dashboard.html";
    }
}

