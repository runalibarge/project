package com.example.translator.service;

import com.example.translator.model.Translation;
import com.example.translator.model.User;
import com.example.translator.repository.TranslationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TranslationService {

    @Autowired
    private TranslationRepository translationRepository;

    private RestTemplate restTemplate = new RestTemplate();

    // TRANSLATE TEXT USING API
    public String translate(String text, String sourceLang, String targetLang) {
        try {
            String encodedText = URLEncoder.encode(text, StandardCharsets.UTF_8);
            String url = "https://api.mymemory.translated.net/get?q=" + encodedText + "&langpair=" + sourceLang + "|" + targetLang;
            Map response = restTemplate.getForObject(url, Map.class);

            if (response != null) {
                Map responseData = (Map) response.get("responseData");
                if (responseData != null) {
                    return (String) responseData.get("translatedText");
                }
            }
        } catch (Exception e) {
            System.out.println("Translation API error: " + e.getMessage());
        }
        return "[Translation failed]";
    }

    // SAVE TRANSLATION HISTORY
    public Translation saveTranslation(String sourceText, String translatedText, String sourceLang, String targetLang, User user) {
        Translation translation = new Translation();
        translation.setSourceText(sourceText);
        translation.setTranslatedText(translatedText);
        translation.setSourceLanguage(sourceLang);
        translation.setTargetLanguage(targetLang);
        translation.setUser(user);
        translation.setCreatedAt(LocalDateTime.now());
        return translationRepository.save(translation);
    }

    // GET LAST 5 TRANSLATIONS FOR DASHBOARD
    public List<Translation> getRecentTranslations(User user) {
        return translationRepository.findTop5ByUserOrderByCreatedAtDesc(user);
    }

    // GET ALL TRANSLATIONS
    public List<Translation> getAllTranslations(User user) {
        return translationRepository.findByUserOrderByCreatedAtDesc(user);
    }
}