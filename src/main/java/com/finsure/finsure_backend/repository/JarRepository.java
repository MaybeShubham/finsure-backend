package com.finsure.finsure_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finsure.finsure_backend.model.Jar;

@Repository
public interface JarRepository extends JpaRepository<Jar, Integer> {
    
    // Custom query to fetch all jars for a specific household, ordered by user_id.
    // This allows the frontend to easily separate 'Personal' vs 'Shared' jars.
    List<Jar> findAllByHouseholdHouseholdIdOrderByUserUserIdAsc(Integer householdId);
    
    // Custom query to find all jars for a specific user (Personal View)
    List<Jar> findAllByUserUserId(Integer userId);
    
    // Custom query to find all jars shared by a household (Shared View)
    List<Jar> findAllByHouseholdHouseholdIdAndUserUserIdIsNull(Integer householdId);
}