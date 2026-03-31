package com.example.translator.controller;

import com.example.translator.model.Translation;
import com.example.translator.model.User;
import com.example.translator.repository.TranslationRepository;
import com.example.translator.service.TranslationService;

import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private TranslationRepository translationRepository;

    // Home / Translate page
    @GetMapping("/")
    public String home(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user != null) {
            model.addAttribute("user", user);
        }

        return "index";
    }

    
    @Autowired
    private TranslationService translationService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model){

    User user = (User) session.getAttribute("user");

    if(user != null){
    model.addAttribute(
    "translations",
    translationService.getRecentTranslations(user)
    );
    }

    return "dashboard";
    }

    
    // Vocabulary page
    @GetMapping("/vocabulary")
    public String vocabulary(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("user", user);

        return "vocabulary";
    }
}