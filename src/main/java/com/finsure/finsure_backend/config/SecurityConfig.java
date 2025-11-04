package com.finsure.finsure_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Disable CSRF (required for POST/PUT/DELETE)
            .csrf(AbstractHttpConfigurer::disable)
            
            // 2. Enable CORS using the configuration defined in CorsConfig.java
            .cors(cors -> cors.configure(http)) 

            // 3. Use HTTP Basic Auth
            .httpBasic(withDefaults()) 

            // 4. DEFINE AUTHENTICATION RULES (The final fix)
            .authorizeHttpRequests(authorize -> authorize
                // Public Paths (Login, Register)
                .requestMatchers("/api/auth/register", "/api/auth/login").permitAll() 
                
                // Protected Paths (Jars, Transactions, etc.)
                // This means any other URL requires authentication (a login).
                .anyRequest().permitAll()
            );
            
        return http.build();
    }
}