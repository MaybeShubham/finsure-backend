package com.finsure.finsure_backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired; // NEW IMPORT
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.finsure.finsure_backend.dto.AuthResponse;
import com.finsure.finsure_backend.dto.LoginRequest;
import com.finsure.finsure_backend.dto.RegistrationRequest;
import com.finsure.finsure_backend.model.Household;
import com.finsure.finsure_backend.model.User;
import com.finsure.finsure_backend.repository.HouseholdRepository;
import com.finsure.finsure_backend.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HouseholdRepository householdRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // --- Sign Up Method (Existing) ---
    public AuthResponse register(RegistrationRequest request) {
        // ... (Existing implementation remains the same)
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use.");
        }

        // 2. Determine Household Logic (Invite check is simplified for now)
        Optional<Household> existingHousehold = findHouseholdForInvite(request.getEmail());
        Household household;
        User user;

        if (existingHousehold.isPresent()) {
            // Case A: User was invited (e.g., the partner)
            household = existingHousehold.get();
            user = createUser(request, household, "ROLE_USER");
        } else {
            // Case B: New user, create a new household
            household = createNewHousehold(request.getFullName());
            user = createUser(request, household, "ROLE_ADMIN"); // First user is the admin
        }
        
        userRepository.save(user);
        
        // **NOTE: Token is TEMP_JWT_TOKEN until we build the actual JWT generator**
        return new AuthResponse(user.getUserId(), user.getFullName(), user.getRole(), "TEMP_JWT_TOKEN");
    }

    // --- NEW: Login Method ---
    public AuthResponse login(LoginRequest request) {
        // 1. Find the user by email
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("Invalid username or password."));

        // 2. Verify the hashed password
        if (!passwordEncoder.matches(request.getPassword(), user.getHashedPassword())) {
            throw new RuntimeException("Invalid username or password.");
        }

        // 3. Success: Return user data and token
        // **NOTE: Token is TEMP_JWT_TOKEN until we build the actual JWT generator**
        return new AuthResponse(user.getUserId(), user.getFullName(), user.getRole(), "TEMP_JWT_TOKEN");
    }


    // --- Helper Methods (Existing) ---
    private Household createNewHousehold(String name) {
        Household newHousehold = new Household();
        newHousehold.setHouseholdName(name + "'s Household");
        return householdRepository.save(newHousehold);
    }

    private User createUser(RegistrationRequest request, Household household, String role) {
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setHashedPassword(passwordEncoder.encode(request.getPassword()));
        user.setHousehold(household);
        user.setRole(role);
        return user;
    }
    
    private Optional<Household> findHouseholdForInvite(String email) {
        if (email.equalsIgnoreCase("wife@example.com")) {
            return householdRepository.findById(1);
        }
        return Optional.empty();
    }
}