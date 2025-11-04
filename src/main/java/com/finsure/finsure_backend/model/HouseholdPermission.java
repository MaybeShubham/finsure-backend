package com.finsure.finsure_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Household_Permissions")
public class HouseholdPermission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer permissionId;

    @Column(nullable = false)
    private boolean canViewPartnerAccounts;
    
    @Column(nullable = false)
    private boolean canViewPartnerJars;

    // --- Relationships ---
    @ManyToOne
    @JoinColumn(name = "owner_user_id", nullable = false)
    private User ownerUser;

    @ManyToOne
    @JoinColumn(name = "target_user_id", nullable = false)
    private User targetUser;

    // --- Getters and Setters ---

    public Integer getPermissionId() {
        return permissionId;
    }

    public void setPermissionId(Integer permissionId) {
        this.permissionId = permissionId;
    }

    public boolean isCanViewPartnerAccounts() {
        return canViewPartnerAccounts;
    }

    public void setCanViewPartnerAccounts(boolean canViewPartnerAccounts) {
        this.canViewPartnerAccounts = canViewPartnerAccounts;
    }

    public boolean isCanViewPartnerJars() {
        return canViewPartnerJars;
    }

    public void setCanViewPartnerJars(boolean canViewPartnerJars) {
        this.canViewPartnerJars = canViewPartnerJars;
    }

    public User getOwnerUser() {
        return ownerUser;
    }

    public void setOwnerUser(User ownerUser) {
        this.ownerUser = ownerUser;
    }

    public User getTargetUser() {
        return targetUser;
    }

    public void setTargetUser(User targetUser) {
        this.targetUser = targetUser;
    }
}