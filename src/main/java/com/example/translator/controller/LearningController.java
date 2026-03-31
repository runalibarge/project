package com.example.translator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/learn")
public class LearningController {
    
    @GetMapping("/vocabulary")
    public String vocabulary(HttpSession session, Model model) {
        // Check login
        if (session.getAttribute("user") == null) {
            return "redirect:/auth/login";
        }
        return "vocabulary";
    }
}