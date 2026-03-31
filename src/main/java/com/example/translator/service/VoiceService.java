package com.example.translator.service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

/**
 * STEP 9 EXPLANATION:
 * Handles voice recognition and text-to-speech
 */
@Service
public class VoiceService {

    private List<String> languages = Arrays.asList("en-US", "es-ES", "fr-FR", "de-DE", "hi-IN", "ja-JP");

    /**
     * Simulate voice recognition
     * In real app, this would call Google Speech API
     */
    public String recognizeSpeech(byte[] audioData, String language) {
        System.out.println("🎤 Processing voice input in " + language);

        // Simulate processing
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Return simulated recognized text
        String[] phrases = {
            "Hello, how are you?",
            "What is your name?",
            "I would like to order food",
            "Where is the nearest hotel?",
            "Thank you very much"
        };

        return phrases[new Random().nextInt(phrases.length)];
    }

    /**
     * Convert text to speech
     */
    public byte[] textToSpeech(String text, String language) {
        System.out.println("🔊 Converting to speech: " + text + " in " + language);

        // In real app, this would return actual audio data
        // For demo, return dummy data
        return "audio data".getBytes();
    }

    public List<String> getSupportedLanguages() {
        return languages;
    }
}