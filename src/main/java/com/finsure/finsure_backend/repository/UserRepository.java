package com.finsure.finsure_backend.repository; // <-- FIXED: Added the underscore

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finsure.finsure_backend.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // This is our first custom method. Spring Data JPA is so smart,
    // it will automatically create the SQL for this function
    // just based on its name.
    // This will be the core of our login system.
    Optional<User> findByEmail(String email);
}