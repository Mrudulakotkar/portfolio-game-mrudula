package com.mrudula.portfolio.controller;

import com.mrudula.portfolio.dto.ProfileDTO;
import com.mrudula.portfolio.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Profile endpoints.
 * Handles all profile-related API requests.
 */
@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    /**
     * Get all profiles
     * GET /api/profile
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllProfiles() {
        List<ProfileDTO> profiles = profileService.getAllProfiles();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", profiles);
        response.put("message", "Profiles retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get profile by ID
     * GET /api/profile/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProfileById(@PathVariable Long id) {
        ProfileDTO profile = profileService.getProfileById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", profile);
        response.put("message", "Profile retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get primary profile (usually the first one)
     * GET /api/profile/primary
     */
    @GetMapping("/primary")
    public ResponseEntity<Map<String, Object>> getPrimaryProfile() {
        ProfileDTO profile = profileService.getPrimaryProfile();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", profile);
        response.put("message", "Primary profile retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new profile
     * POST /api/profile
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createProfile(@RequestBody ProfileDTO profileDTO) {
        ProfileDTO createdProfile = profileService.createProfile(profileDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", createdProfile);
        response.put("message", "Profile created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Update an existing profile
     * PUT /api/profile/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProfile(
            @PathVariable Long id,
            @RequestBody ProfileDTO profileDTO) {
        ProfileDTO updatedProfile = profileService.updateProfile(id, profileDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", updatedProfile);
        response.put("message", "Profile updated successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a profile
     * DELETE /api/profile/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteProfile(@PathVariable Long id) {
        profileService.deleteProfile(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Profile deleted successfully");
        return ResponseEntity.ok(response);
    }
}
