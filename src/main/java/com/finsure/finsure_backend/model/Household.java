package com.finsure.finsure_backend.model; // <-- FIXED: Added underscore

import jakarta.persistence.*;
import java.util.Set;

// --- These imports fix the "cannot be resolved" errors ---
import com.finsure.finsure_backend.model.User;
import com.finsure.finsure_backend.model.Account;
import com.finsure.finsure_backend.model.Jar;
// ---------------------------------------------------------

@Entity
@Table(name = "Household")
public class Household {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer householdId;

    private String householdName;

    private boolean isPremium = false;

    // --- Relationships ---
    @OneToMany(mappedBy = "household")
    private Set<User> users;

    @OneToMany(mappedBy = "household")
    private Set<Account> accounts;
    
    @OneToMany(mappedBy = "household")
    private Set<Jar> jars;

    // (We will add more relationships later)

    // --- Getters and Setters (Java boilerplate) ---
    // JPA needs these to create the objects

    public Integer getHouseholdId() {
        return householdId;
    }

    public void setHouseholdId(Integer householdId) {
        this.householdId = householdId;
    }

    public String getHouseholdName() {
        return householdName;
    }

    public void setHouseholdName(String householdName) {
        this.householdName = householdName;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setPremium(boolean isPremium) {
        this.isPremium = isPremium;
    }

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    public Set<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Set<Account> accounts) {
        this.accounts = accounts;
    }

    public Set<Jar> getJars() {
        return jars;
    }

    public void setJars(Set<Jar> jars) {
        this.jars = jars;
    }
}