package com.example.translator.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

/**
 * STEP 8 EXPLANATION:
 * This service adds cultural context to translations
 * Makes your app UNIQUE!
 */
@Service
public class CulturalService {

    private Map<String, String> culturalNotes = new HashMap<>();

    public CulturalService() {
        // Initialize cultural notes
        culturalNotes.put("hello",
            "👋 'Hello' is a universal greeting. In formal situations, use 'Good morning/afternoon/evening'.");

        culturalNotes.put("thank you",
            "🙏 Expressing gratitude is important in all cultures. In some cultures, a small bow or gesture accompanies thanks.");

        culturalNotes.put("please",
            "🎯 'Please' is a politeness marker. In some cultures, tone of voice is more important than the word itself.");

        culturalNotes.put("goodbye",
            "👋 In many cultures, goodbye is accompanied by wishes for a good day or safe journey.");

        culturalNotes.put("how are you",
            "💭 In English-speaking countries, this is a greeting, not a real question about health. Reply with 'I'm fine, thanks'.");
    }

    public String getCulturalNote(String text) {
        String key = text.toLowerCase().trim();

        if (culturalNotes.containsKey(key)) {
            return culturalNotes.get(key);
        }

        // For phrases not in our database
        if (text.length() > 10) {
            return "📚 This phrase is commonly used in daily conversations. The tone may vary based on context.";
        }

        return "✨ This expression may have different meanings in different cultures. Use with appropriate context.";
    }

    public Map<String, String> getAllCulturalNotes() {
        return culturalNotes;
    }
}