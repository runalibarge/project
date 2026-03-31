package com.example.translator.model;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "languages")
public class Language {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    private String nativeName;

    private String flag;

    private String region;

    @ElementCollection
    @CollectionTable(name = "language_translations",
                     joinColumns = @JoinColumn(name = "language_id"))
    @MapKeyColumn(name = "english_word")
    @Column(name = "translated_word", length = 500)
    private Map<String, String> dictionary = new HashMap<>();

    // Constructors
    public Language() {}

    public Language(String code, String name, String nativeName, String flag) {
        this.code = code;
        this.name = name;
        this.nativeName = nativeName;
        this.flag = flag;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNativeName() { return nativeName; }
    public void setNativeName(String nativeName) { this.nativeName = nativeName; }

    public String getFlag() { return flag; }
    public void setFlag(String flag) { this.flag = flag; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public Map<String, String> getDictionary() { return dictionary; }
    public void setDictionary(Map<String, String> dictionary) { this.dictionary = dictionary; }
}