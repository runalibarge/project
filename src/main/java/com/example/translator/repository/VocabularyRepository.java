package com.example.translator.repository;

import com.example.translator.model.User;
import com.example.translator.model.VocabularyWord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VocabularyRepository extends JpaRepository<VocabularyWord, Long> {
    
    List<VocabularyWord> findByUserOrderByCreatedAtDesc(User user);
    
    Optional<VocabularyWord> findByIdAndUser(Long id, User user);
    
    // ✅ This method belongs HERE, not in UserRepository
    List<VocabularyWord> findByUserAndSourceLanguage(User user, String sourceLanguage);
    
    List<VocabularyWord> findByUserAndWordContainingIgnoreCase(User user, String keyword);
    
    long countByUser(User user);
    
    boolean existsByUserAndWord(User user, String word);
    
    void deleteByUserAndId(User user, Long id);
}