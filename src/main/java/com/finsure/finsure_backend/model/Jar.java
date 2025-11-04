package com.finsure.finsure_backend.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Jar")
public class Jar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer jarId;

    @Column(nullable = false)
    private String jarName;

    @Column(nullable = false)
    private BigDecimal goalAmount;

    // --- Relationships ---
    
    // 1. Mandatory link to Household
    @ManyToOne
    @JoinColumn(name = "household_id", nullable = false)
    private Household household;

    // 2. Optional link to User (The key fix!)
    // We explicitly set optional=true so JPA allows a NULL user_id for shared jars.
    @ManyToOne(optional = true) 
    @JoinColumn(name = "user_id") 
    private User user; // This is the 'personal' owner

    // --- Getters and Setters ---

    public Integer getJarId() {
        return jarId;
    }

    public void setJarId(Integer jarId) {
        this.jarId = jarId;
    }

    public String getJarName() {
        return jarName;
    }

    public void setJarName(String jarName) {
        this.jarName = jarName;
    }

    public BigDecimal getGoalAmount() {
        return goalAmount;
    }

    public void setGoalAmount(BigDecimal goalAmount) {
        this.goalAmount = goalAmount;
    }

    public Household getHousehold() {
        return household;
    }

    public void setHousehold(Household household) {
        this.household = household;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}