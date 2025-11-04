package com.finsure.finsure_backend.dto;

public class AuthResponse {
    // We send back the user's details and a JWT (which we'll add later)
    private Integer userId;
    private String fullName;
    private String role;
    private String token; // Placeholder for JWT

    public AuthResponse(Integer userId, String fullName, String role, String token) {
        this.userId = userId;
        this.fullName = fullName;
        this.role = role;
        this.token = token;
    }
    
    // --- Getters and Setters ---
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}