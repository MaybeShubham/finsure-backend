package com.finsure.finsure_backend.dto; // <-- FIXED: Package now matches file location

import java.math.BigDecimal;

public class JarResponse {
    private Integer id;
    private String name;
    private BigDecimal goalAmount;
    private BigDecimal currentAmount = BigDecimal.ZERO; // Placeholder

    public JarResponse(Integer id, String name, BigDecimal goalAmount) {
        this.id = id;
        this.name = name;
        this.goalAmount = goalAmount;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getGoalAmount() {
        return goalAmount;
    }

    public void setGoalAmount(BigDecimal goalAmount) {
        this.goalAmount = goalAmount;
    }

    public BigDecimal getCurrentAmount() {
        return currentAmount;
    }

    public void setCurrentAmount(BigDecimal currentAmount) {
        this.currentAmount = currentAmount;
    }
}