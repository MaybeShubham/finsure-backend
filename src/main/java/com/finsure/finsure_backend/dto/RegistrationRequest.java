package com.finsure.finsure_backend.dto;

public class RegistrationRequest {
    // This is the data the user types into the signup form
    private String fullName;
    private String email;
    private String password;

    // --- Getters and Setters ---
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}