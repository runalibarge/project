package com.example.translator.controller;

import com.example.translator.model.VocabularyWord;
import com.example.translator.service.VocabularyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vocabulary")
@CrossOrigin(origins = "*")
public class VocabularyController {

    @Autowired
    private VocabularyService vocabularyService;

    // ADD WORD
    @PostMapping("/add")
    public Map<String, Object> addWord(
            @RequestParam String word,
            @RequestParam String translation,
            @RequestParam String sourceLanguage,
            @RequestParam String targetLanguage,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        VocabularyWord newWord = vocabularyService.addWord(username, word, translation, sourceLanguage, targetLanguage);
        
        if (newWord != null) {
            response.put("success", true);
            response.put("message", "Word added successfully");
            response.put("word", newWord);
        } else {
            response.put("success", false);
            response.put("error", "Word already exists");
        }
        return response;
    }

    // GET ALL WORDS
    @GetMapping("/all")
    public Map<String, Object> getAllWords(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        List<VocabularyWord> words = vocabularyService.getAllWords(username);
        response.put("success", true);
        response.put("words", words);
        response.put("count", words.size());
        return response;
    }

    // GET WORD BY ID
    @GetMapping("/get/{id}")
    public Map<String, Object> getWordById(@PathVariable Long id, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        VocabularyWord word = vocabularyService.getWordById(id, username);
        if (word != null) {
            response.put("success", true);
            response.put("word", word);
        } else {
            response.put("success", false);
            response.put("error", "Word not found");
        }
        return response;
    }

    // GET WORDS BY LANGUAGE - FIXED
    @GetMapping("/language/{language}")
    public Map<String, Object> getWordsByLanguage(@PathVariable String language, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        List<VocabularyWord> words = vocabularyService.getWordsByLanguage(username, language);
        response.put("success", true);
        response.put("words", words);
        response.put("count", words.size());
        return response;
    }

    // SEARCH WORDS
    @GetMapping("/search")
    public Map<String, Object> searchWords(@RequestParam String keyword, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        List<VocabularyWord> words = vocabularyService.searchWords(username, keyword);
        response.put("success", true);
        response.put("words", words);
        response.put("count", words.size());
        return response;
    }

    // GET WORD COUNT
    @GetMapping("/count")
    public Map<String, Object> getWordCount(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        long count = vocabularyService.getWordCount(username);
        response.put("success", true);
        response.put("count", count);
        return response;
    }

    // UPDATE WORD
    @PutMapping("/update/{id}")
    public Map<String, Object> updateWord(
            @PathVariable Long id,
            @RequestParam String word,
            @RequestParam String translation,
            @RequestParam(required = false) String notes,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        VocabularyWord updatedWord = vocabularyService.updateWord(id, username, word, translation, notes);
        
        if (updatedWord != null) {
            response.put("success", true);
            response.put("message", "Word updated successfully");
            response.put("word", updatedWord);
        } else {
            response.put("success", false);
            response.put("error", "Failed to update word");
        }
        return response;
    }

    // INCREMENT REVIEW COUNT
    @PutMapping("/review/{id}")
    public Map<String, Object> incrementReviewCount(@PathVariable Long id, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        VocabularyWord updatedWord = vocabularyService.incrementReviewCount(id, username);
        
        if (updatedWord != null) {
            response.put("success", true);
            response.put("reviewCount", updatedWord.getReviewCount());
        } else {
            response.put("success", false);
            response.put("error", "Failed to update review count");
        }
        return response;
    }

    // DELETE WORD
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteWord(@PathVariable Long id, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        boolean deleted = vocabularyService.deleteWord(id, username);
        
        if (deleted) {
            response.put("success", true);
            response.put("message", "Word deleted successfully");
        } else {
            response.put("success", false);
            response.put("error", "Failed to delete word");
        }
        return response;
    }

    // DELETE ALL WORDS
    @DeleteMapping("/delete-all")
    public Map<String, Object> deleteAllWords(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        String username = (String) session.getAttribute("username");
        
        if (username == null) {
            response.put("success", false);
            response.put("error", "Please login first");
            return response;
        }
        
        boolean deleted = vocabularyService.deleteAllWords(username);
        
        if (deleted) {
            response.put("success", true);
            response.put("message", "All words deleted successfully");
        } else {
            response.put("success", false);
            response.put("error", "Failed to delete words");
        }
        return response;
    }
}