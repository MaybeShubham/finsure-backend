package com.finsure.finsure_backend.controller;

import java.util.List; // <-- FIXED: Removed .jar from import

import org.springframework.beans.factory.annotation.Autowired; // <-- FIXED: Removed .jar from import
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finsure.finsure_backend.dto.JarRequest;
import com.finsure.finsure_backend.dto.JarResponse;
import com.finsure.finsure_backend.service.JarService;

@RestController
@RequestMapping("/api/jars")
public class JarController {

    @Autowired
    private JarService jarService;

    // --- C: CREATE ENDPOINT (Existing) ---
    // POST /api/jars/create?userId={userId}
    @PostMapping("/create")
    public ResponseEntity<JarResponse> createJar(
        @RequestBody JarRequest request,
        @RequestParam Integer userId
    ) {
        JarResponse response = jarService.createJar(request, userId);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // --- R: READ ENDPOINT (Existing) ---
    // GET /api/jars?userId={userId}&viewType={viewType}
    @GetMapping
    public ResponseEntity<List<JarResponse>> getJars(
        @RequestParam Integer userId,
        @RequestParam String viewType
    ) {
        List<JarResponse> response = jarService.getJarsByView(userId, viewType);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    // --- U: UPDATE ENDPOINT (NEW) ---
    // PUT /api/jars/{jarId}
    @PutMapping("/{jarId}")
    public ResponseEntity<JarResponse> updateJar(
        @PathVariable Integer jarId,
        @RequestBody JarRequest request
    ) {
        try {
            JarResponse response = jarService.updateJar(jarId, request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    // --- D: DELETE ENDPOINT (NEW) ---
    // DELETE /api/jars/{jarId}
    @DeleteMapping("/{jarId}")
    public ResponseEntity<Void> deleteJar(@PathVariable Integer jarId) {
        try {
            jarService.deleteJar(jarId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content is standard for successful deletion
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}