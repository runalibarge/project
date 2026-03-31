package com.example.translator.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // ✅ Disable CSRF completely (fixes 403)
            .csrf(csrf -> csrf.disable())

            // ✅ Allow ALL requests (important for your project submission)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )

            // ❌ Disable Spring Security login
            .formLogin(form -> form.disable())

            .logout(logout -> logout.disable());

        return http.build();
    }

    // ✅ Required for your password encoder error
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}