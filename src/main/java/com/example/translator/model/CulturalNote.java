package com.example.translator.model;

public class CulturalNote {
    private Long id;
    private String phrase;
    private String literalMeaning;
    private String culturalMeaning;
    private String country;
    private String usageContext;

    public CulturalNote() {}

    public CulturalNote(String phrase, String literalMeaning,
                        String culturalMeaning, String country) {
        this.phrase = phrase;
        this.literalMeaning = literalMeaning;
        this.culturalMeaning = culturalMeaning;
        this.country = country;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPhrase() { return phrase; }
    public void setPhrase(String phrase) { this.phrase = phrase; }

    public String getLiteralMeaning() { return literalMeaning; }
    public void setLiteralMeaning(String literalMeaning) { this.literalMeaning = literalMeaning; }

    public String getCulturalMeaning() { return culturalMeaning; }
    public void setCulturalMeaning(String culturalMeaning) { this.culturalMeaning = culturalMeaning; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getUsageContext() { return usageContext; }
    public void setUsageContext(String usageContext) { this.usageContext = usageContext; }
}