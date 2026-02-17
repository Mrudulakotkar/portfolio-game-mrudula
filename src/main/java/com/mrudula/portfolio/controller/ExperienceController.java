package com.mrudula.portfolio.controller;

import com.mrudula.portfolio.dto.ExperienceDTO;
import com.mrudula.portfolio.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Experience endpoints.
 * Handles all work experience-related API requests.
 */
@RestController
@RequestMapping("/api/experience")
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    /**
     * Get all experiences
     * GET /api/experience
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllExperiences() {
        List<ExperienceDTO> experiences = experienceService.getAllExperiences();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", experiences);
        response.put("message", "Experiences retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get current jobs
     * GET /api/experience/current
     */
    @GetMapping("/current")
    public ResponseEntity<Map<String, Object>> getCurrentJobs() {
        List<ExperienceDTO> experiences = experienceService.getCurrentJobs();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", experiences);
        response.put("message", "Current jobs retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get experience by ID
     * GET /api/experience/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getExperienceById(@PathVariable Long id) {
        ExperienceDTO experience = experienceService.getExperienceById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", experience);
        response.put("message", "Experience retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new experience
     * POST /api/experience
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createExperience(@RequestBody ExperienceDTO experienceDTO) {
        ExperienceDTO createdExperience = experienceService.createExperience(experienceDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", createdExperience);
        response.put("message", "Experience created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Update an existing experience
     * PUT /api/experience/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateExperience(
            @PathVariable Long id,
            @RequestBody ExperienceDTO experienceDTO) {
        ExperienceDTO updatedExperience = experienceService.updateExperience(id, experienceDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", updatedExperience);
        response.put("message", "Experience updated successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Delete an experience
     * DELETE /api/experience/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteExperience(@PathVariable Long id) {
        experienceService.deleteExperience(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Experience deleted successfully");
        return ResponseEntity.ok(response);
    }
}
