package com.example.translator.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "vocabulary")
public class VocabularyWord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @Column(nullable = false)
    private String word;
    
    @Column(nullable = false)
    private String translation;
    
    private String sourceLanguage;
    
    private String targetLanguage;
    
    @Column(length = 500)
    private String notes;
    
    private int reviewCount = 0;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime lastReviewed;
    
    public VocabularyWord() {
        this.createdAt = LocalDateTime.now();
        this.reviewCount = 0;
    }
    
    public VocabularyWord(String word, String translation, String sourceLanguage, String targetLanguage) {
        this.word = word;
        this.translation = translation;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.createdAt = LocalDateTime.now();
        this.reviewCount = 0;
    }
    
    // Getters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getWord() { return word; }
    public String getTranslation() { return translation; }
    public String getSourceLanguage() { return sourceLanguage; }
    public String getTargetLanguage() { return targetLanguage; }
    public String getNotes() { return notes; }
    public int getReviewCount() { return reviewCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLastReviewed() { return lastReviewed; }
    
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setWord(String word) { this.word = word; }
    public void setTranslation(String translation) { this.translation = translation; }
    public void setSourceLanguage(String sourceLanguage) { this.sourceLanguage = sourceLanguage; }
    public void setTargetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setLastReviewed(LocalDateTime lastReviewed) { this.lastReviewed = lastReviewed; }
}