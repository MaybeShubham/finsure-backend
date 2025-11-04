package com.finsure.finsure_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Allows all paths
                .allowedOrigins("http://localhost:5173", "http://127.0.0.1:5173") // The exact address of your React frontend
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Allows common API methods
                .allowedHeaders("*") // Allows all headers
                .allowCredentials(true); // Allows cookies/authentication headers
    }
}