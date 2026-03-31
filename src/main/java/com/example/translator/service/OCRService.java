package com.example.translator.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 * STEP 10 EXPLANATION:
 * Handles text extraction from images
 */
@Service
public class OCRService {

    /**
     * Extract text from uploaded image
     */
    public String extractTextFromImage(MultipartFile file) {
        System.out.println("📷 Processing image: " + file.getOriginalFilename());

        try {
            // Get file info
            String fileName = file.getOriginalFilename();
            long fileSize = file.getSize();

            System.out.println("   File: " + fileName + " (" + fileSize + " bytes)");

            // Simulate OCR processing
            Thread.sleep(1500);

            // Return different text based on filename for demo
            if (fileName != null) {
                if (fileName.toLowerCase().contains("menu")) {
                    return "Today's Special:\n• Pizza - $12.99\n• Pasta - $10.99\n• Salad - $8.99";
                } else if (fileName.toLowerCase().contains("sign")) {
                    return "Welcome to New York\nOpen 24/7\nFree WiFi Available";
                } else if (fileName.toLowerCase().contains("book")) {
                    return "Chapter 1: The Beginning\nIt was a dark and stormy night...";
                } else if (fileName.toLowerCase().contains("document")) {
                    return "CONFIDENTIAL\nMeeting Minutes\nDate: February 24, 2026";
                }
            }

            return "Extracted Text: Hello World!\nThis text was extracted from your image using OCR technology.";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error processing image: " + e.getMessage();
        }
    }

    /**
     * Detect language of text in image
     */
    public String detectImageLanguage(MultipartFile file) {
        String text = extractTextFromImage(file);

        if (text.contains("Hola") || text.contains("Gracias")) {
            return "Spanish";
        } else if (text.contains("Bonjour") || text.contains("Merci")) {
            return "French";
        } else if (text.contains("Hallo") || text.contains("Danke")) {
            return "German";
        } else if (text.matches(".*[\\u0900-\\u097F].*")) {
            return "Hindi";
        }

        return "English";
    }
}