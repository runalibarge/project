package com.example.translator.service;

import com.example.translator.model.User;

public interface UserService {
    User registerUser(String username, String email, String password, String fullName);
    User getCurrentUser();
    void updateLastLogin(String username);
    boolean userExists(String username);
    User findByUsername(String username);
    User findByEmail(String email);
    boolean validateUser(String username, String password);
}