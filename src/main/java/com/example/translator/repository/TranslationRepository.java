package com.example.translator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.translator.model.Translation;
import com.example.translator.model.User;

import java.util.List;

public interface TranslationRepository extends JpaRepository<Translation, Long> {

    List<Translation> findTop5ByUserOrderByCreatedAtDesc(User user);

    List<Translation> findByUserOrderByCreatedAtDesc(User user);

    long countByUser(User user);
}