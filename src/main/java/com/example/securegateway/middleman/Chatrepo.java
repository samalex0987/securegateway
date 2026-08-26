package com.example.securegateway.middleman;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.securegateway.employee.Chat;

public interface Chatrepo extends JpaRepository<Chat, Long> {
        
    }
