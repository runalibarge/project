package com.example.translator.service;

import com.example.translator.model.User;
import com.example.translator.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public User registerUser(String username, String email, String password, String fullName) {
        
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }
        
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }
        
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));

        // ❌ REMOVED:
        // user.setFullName(fullName);
        // user.setCreatedAt(LocalDateTime.now());
        // user.setActive(true);

        return userRepository.save(user);
    }
    
    @Override
    public User getCurrentUser() {
        try {
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            if (principal instanceof UserDetails) {
                String username = ((UserDetails) principal).getUsername();
                return findByUsername(username);
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }
    
    @Override
    public void updateLastLogin(String username) {
        // ❌ last_login removed → do nothing OR remove method
    }
    
    @Override
    public boolean userExists(String username) {
        return userRepository.existsByUsername(username);
    }
    
    @Override
    public User findByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.orElse(null);
    }
    
    @Override
    public User findByEmail(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        return user.orElse(null);
    }
    
    @Override
    public boolean validateUser(String username, String password) {
        User user = findByUsername(username);
        
        if (user != null) {
            return passwordEncoder.matches(password, user.getPassword());
        }
        
        return false;
    }
}