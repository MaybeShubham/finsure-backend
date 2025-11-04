package com.finsure.finsure_backend.dto; // <-- FIXED: Package now matches file location

import java.math.BigDecimal;

public class JarRequest {
    private String name;
    private BigDecimal goalAmount;
    private Boolean isPersonal; // Determines if user_id is set or null

    // Getters and Setters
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

    public Boolean getIsPersonal() {
        return isPersonal;
    }

    public void setIsPersonal(Boolean isPersonal) {
        this.isPersonal = isPersonal;
    }
}