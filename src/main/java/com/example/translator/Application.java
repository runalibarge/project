package com.example.translator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * STEP 3 EXPLANATION:
 * This is the main entry point of your Spring Boot application.
 * @SpringBootApplication tells Spring to:
 * 1. Auto-configure the application
 * 2. Scan for components in this package
 * 3. Enable auto-configuration
 */
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        // This starts the embedded Tomcat server and your application
        SpringApplication.run(Application.class, args);
        System.out.println("========================================");
        System.out.println("✅ Language Translator Started!");
        System.out.println("🌐 Open your browser and go to: http://localhost:8080");
        System.out.println("========================================");
    }
}