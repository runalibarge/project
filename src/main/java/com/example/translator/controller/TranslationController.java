package com.example.translator.controller;

import com.example.translator.model.User;
import com.example.translator.service.TranslationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/translate")
@CrossOrigin(origins = "*")
public class TranslationController {

    @Autowired
    private TranslationService translationService;

    @PostMapping
    public Map<String, Object> translate(
            @RequestParam String text,
            @RequestParam String sourceLang,
            @RequestParam String targetLang,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            User user = (User) session.getAttribute("user");

            // MyMemory API cannot use "auto"
            String apiSourceLang = sourceLang.equals("auto") ? "en" : sourceLang;

            // Translate
            String translatedText = translationService.translate(text, apiSourceLang, targetLang);

            // Save to DB only if user exists
            if (user != null) {
                translationService.saveTranslation(
                        text,
                        translatedText,
                        sourceLang,
                        targetLang,
                        user
                );
            }

            response.put("success", true);
            response.put("translatedText", translatedText);

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }

        return response;
    }
}