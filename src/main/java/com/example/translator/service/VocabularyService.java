package com.example.translator.service;

import com.example.translator.model.User;
import com.example.translator.model.VocabularyWord;
import com.example.translator.repository.UserRepository;
import com.example.translator.repository.VocabularyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VocabularyService {

    @Autowired
    private VocabularyRepository vocabularyRepository;
    
    @Autowired
    private UserRepository userRepository;

    // CREATE
    public VocabularyWord addWord(String username, String word, String translation, String sourceLanguage, String targetLanguage) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                if (vocabularyRepository.existsByUserAndWord(user, word)) {
                    return null;
                }
                VocabularyWord vocabWord = new VocabularyWord(word, translation, sourceLanguage, targetLanguage);
                vocabWord.setUser(user);
                return vocabularyRepository.save(vocabWord);
            }
        } catch (Exception e) {
            System.err.println("Error adding word: " + e.getMessage());
        }
        return null;
    }

    // READ - Get all words
    public List<VocabularyWord> getAllWords(String username) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                return vocabularyRepository.findByUserOrderByCreatedAtDesc(userOpt.get());
            }
        } catch (Exception e) {
            System.err.println("Error getting words: " + e.getMessage());
        }
        return new ArrayList<>();
    }
    
    // READ - Get word by ID
    public VocabularyWord getWordById(Long wordId, String username) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                Optional<VocabularyWord> wordOpt = vocabularyRepository.findByIdAndUser(wordId, userOpt.get());
                return wordOpt.orElse(null);
            }
        } catch (Exception e) {
            System.err.println("Error getting word: " + e.getMessage());
        }
        return null;
    }
    
    // READ - Get words by language - ✅ ADD THIS METHOD
    public List<VocabularyWord> getWordsByLanguage(String username, String language) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                return vocabularyRepository.findByUserAndSourceLanguage(userOpt.get(), language);
            }
        } catch (Exception e) {
            System.err.println("Error getting words by language: " + e.getMessage());
        }
        return new ArrayList<>();
    }
    
    // READ - Search words
    public List<VocabularyWord> searchWords(String username, String keyword) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                return vocabularyRepository.findByUserAndWordContainingIgnoreCase(userOpt.get(), keyword);
            }
        } catch (Exception e) {
            System.err.println("Error searching words: " + e.getMessage());
        }
        return new ArrayList<>();
    }
    
    // READ - Get word count
    public long getWordCount(String username) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                return vocabularyRepository.countByUser(userOpt.get());
            }
        } catch (Exception e) {
            System.err.println("Error getting word count: " + e.getMessage());
        }
        return 0;
    }

    // UPDATE
    public VocabularyWord updateWord(Long wordId, String username, String word, String translation, String notes) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                Optional<VocabularyWord> wordOpt = vocabularyRepository.findByIdAndUser(wordId, userOpt.get());
                if (wordOpt.isPresent()) {
                    VocabularyWord vocabWord = wordOpt.get();
                    vocabWord.setWord(word);
                    vocabWord.setTranslation(translation);
                    vocabWord.setNotes(notes);
                    return vocabularyRepository.save(vocabWord);
                }
            }
        } catch (Exception e) {
            System.err.println("Error updating word: " + e.getMessage());
        }
        return null;
    }

    // UPDATE - Increment review count
    public VocabularyWord incrementReviewCount(Long wordId, String username) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                Optional<VocabularyWord> wordOpt = vocabularyRepository.findByIdAndUser(wordId, userOpt.get());
                if (wordOpt.isPresent()) {
                    VocabularyWord word = wordOpt.get();
                    word.setReviewCount(word.getReviewCount() + 1);
                    word.setLastReviewed(LocalDateTime.now());
                    return vocabularyRepository.save(word);
                }
            }
        } catch (Exception e) {
            System.err.println("Error incrementing review count: " + e.getMessage());
        }
        return null;
    }

    // DELETE
    public boolean deleteWord(Long wordId, String username) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                vocabularyRepository.deleteByUserAndId(userOpt.get(), wordId);
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error deleting word: " + e.getMessage());
        }
        return false;
    }
    
    // DELETE ALL
    public boolean deleteAllWords(String username) {
        try {
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                List<VocabularyWord> words = vocabularyRepository.findByUserOrderByCreatedAtDesc(userOpt.get());
                vocabularyRepository.deleteAll(words);
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error deleting all words: " + e.getMessage());
        }
        return false;
    }
}