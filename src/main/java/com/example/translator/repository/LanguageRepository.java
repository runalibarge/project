package com.example.translator.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.translator.model.Language;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {

    // Find language by code
    Optional<Language> findByCode(String code);

    // Find all languages by region
    List<Language> findByRegionOrderByNameAsc(String region);

    // Find all Indian languages
    @Query("SELECT l FROM Language l WHERE l.region = 'Indian' ORDER BY l.name")
    List<Language> findIndianLanguages();

    // Search languages
    @Query("SELECT l FROM Language l WHERE LOWER(l.name) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(l.code) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Language> searchLanguages(@Param("search") String search);

    // Get translation for a word
    @Query("SELECT l.dictionary[:word] FROM Language l WHERE l.code = :code")
    Optional<String> getTranslation(@Param("code") String code, @Param("word") String word);

    // Check if language supports a word
    @Query("SELECT KEY(w) FROM Language l JOIN l.dictionary w WHERE l.code = :code AND KEY(w) = :word")
    Optional<String> hasTranslation(@Param("code") String code, @Param("word") String word);
}