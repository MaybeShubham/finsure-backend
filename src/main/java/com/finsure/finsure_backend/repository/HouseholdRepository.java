package com.finsure.finsure_backend.repository; // <-- FIXED: Added the underscore

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finsure.finsure_backend.model.Household;

@Repository // Tells Spring this is a Repository bean
public interface HouseholdRepository extends JpaRepository<Household, Integer> {
    // By extending JpaRepository, we get all these methods for free:
    // - save()
    // - findById()
    // - findAll()
    // - delete()
    // ...and many more!
}