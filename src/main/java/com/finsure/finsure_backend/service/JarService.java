package com.finsure.finsure_backend.service;

import java.util.List; // <-- FIXED: Removed .jar from import
import java.util.stream.Collectors; // <-- FIXED: Removed .jar from import

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finsure.finsure_backend.dto.JarRequest;
import com.finsure.finsure_backend.dto.JarResponse;
import com.finsure.finsure_backend.model.Household;
import com.finsure.finsure_backend.model.Jar;
import com.finsure.finsure_backend.model.User;
import com.finsure.finsure_backend.repository.HouseholdRepository;
import com.finsure.finsure_backend.repository.JarRepository;
import com.finsure.finsure_backend.repository.UserRepository;

@Service
public class JarService {

    @Autowired
    private JarRepository jarRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HouseholdRepository householdRepository;

    // --- C: CREATE (Add New Jar) (Existing Code) ---
    public JarResponse createJar(JarRequest request, Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Household household = user.getHousehold();

        Jar newJar = new Jar();
        newJar.setJarName(request.getName());
        newJar.setGoalAmount(request.getGoalAmount());
        newJar.setHousehold(household);
        
        // CRITICAL LOGIC: Set user_id based on isPersonal flag
        if (request.getIsPersonal()) {
            newJar.setUser(user);
        } else {
            newJar.setUser(null); // Shared jar
        }

        Jar savedJar = jarRepository.save(newJar);
        return new JarResponse(savedJar.getJarId(), savedJar.getJarName(), savedJar.getGoalAmount());
    }

    // --- R: READ (Fetch Jars) (Existing Code) ---
    public List<JarResponse> getJarsByView(Integer userId, String viewType) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Jar> jars;

        if ("personal".equalsIgnoreCase(viewType)) {
            jars = jarRepository.findAllByUserUserId(userId);
        } else if ("shared".equalsIgnoreCase(viewType)) {
            jars = jarRepository.findAllByHouseholdHouseholdIdAndUserUserIdIsNull(user.getHousehold().getHouseholdId());
        } else {
            throw new IllegalArgumentException("Invalid view type.");
        }

        return jars.stream()
                .map(jar -> new JarResponse(jar.getJarId(), jar.getJarName(), jar.getGoalAmount()))
                .collect(Collectors.toList());
    }
    
    // --- U: UPDATE (Edit Jar Goal/Name) ---
    public JarResponse updateJar(Integer jarId, JarRequest request) {
        Jar existingJar = jarRepository.findById(jarId)
                .orElseThrow(() -> new RuntimeException("Jar not found with ID: " + jarId));
        
        // Update fields if they are provided in the request
        if (request.getName() != null) {
            existingJar.setJarName(request.getName());
        }
        if (request.getGoalAmount() != null) {
            existingJar.setGoalAmount(request.getGoalAmount());
        }
        
        Jar updatedJar = jarRepository.save(existingJar);
        return new JarResponse(updatedJar.getJarId(), updatedJar.getJarName(), updatedJar.getGoalAmount());
    }

    // --- D: DELETE (Delete Jar) ---
    public void deleteJar(Integer jarId) {
        if (!jarRepository.existsById(jarId)) {
            throw new RuntimeException("Jar not found with ID: " + jarId);
        }
        jarRepository.deleteById(jarId);
    }
}