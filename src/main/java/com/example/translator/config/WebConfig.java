package com.example.translator.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * STEP 4 EXPLANATION:
 * This class configures how web requests are handled.
 * It maps URLs to view names without needing controllers.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // When user goes to "/", show index.html
        registry.addViewController("/").setViewName("index");
        // When user goes to "/index", show index.html
        registry.addViewController("/index").setViewName("index");
        // When user goes to "/login", show login.html
        registry.addViewController("/login").setViewName("login");
        // When user goes to "/register", show register.html
        registry.addViewController("/register").setViewName("register");
        // When user goes to "/dashboard", show dashboard.html
        registry.addViewController("/dashboard").setViewName("dashboard");
    }
}