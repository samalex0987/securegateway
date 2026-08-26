package com.example.securegateway.services;

import com.example.securegateway.employee.Chat;
import com.example.securegateway.middleman.Chatrepo;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final Chatrepo chatRepository;

    public ChatController(Chatrepo chatRepository) {
        this.chatRepository = chatRepository;
    }

    @PostMapping("/send")
    public Chat sendMessage(
            @RequestParam String message,
            HttpSession session) {

        String sender = (String) session.getAttribute("employeeName");

        if (sender == null) {
            throw new RuntimeException("User not logged in");
        }

        Chat chat = new Chat();

        chat.setSender(sender);
        chat.setMessage(message);
        chat.setTimestamp(LocalDateTime.now());

        return chatRepository.save(chat);
    }

    @GetMapping("/history")
    public List<Chat> getChatHistory() {

        return chatRepository.findAll();
    }
}