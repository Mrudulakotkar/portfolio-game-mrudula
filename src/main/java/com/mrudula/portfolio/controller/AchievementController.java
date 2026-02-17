package com.mrudula.portfolio.controller;

import com.mrudula.portfolio.dto.AchievementDTO;
import com.mrudula.portfolio.service.AchievementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Achievements endpoints.
 * Handles all certification, award, and accomplishment-related API requests.
 */
@RestController
@RequestMapping("/api/achievements")
public class AchievementController {

    @Autowired
    private AchievementService achievementService;

    /**
     * Get all achievements
     * GET /api/achievements
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAchievements() {
        List<AchievementDTO> achievements = achievementService.getAllAchievements();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", achievements);
        response.put("message", "Achievements retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get achievements by type
     * GET /api/achievements/type/{type}
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<Map<String, Object>> getAchievementsByType(@PathVariable String type) {
        List<AchievementDTO> achievements = achievementService.getAchievementsByType(type);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", achievements);
        response.put("message", "Achievements retrieved by type");
        return ResponseEntity.ok(response);
    }

    /**
     * Get achievement by ID
     * GET /api/achievements/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAchievementById(@PathVariable Long id) {
        AchievementDTO achievement = achievementService.getAchievementById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", achievement);
        response.put("message", "Achievement retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new achievement
     * POST /api/achievements
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAchievement(@RequestBody AchievementDTO achievementDTO) {
        AchievementDTO createdAchievement = achievementService.createAchievement(achievementDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", createdAchievement);
        response.put("message", "Achievement created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Update an existing achievement
     * PUT /api/achievements/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateAchievement(
            @PathVariable Long id,
            @RequestBody AchievementDTO achievementDTO) {
        AchievementDTO updatedAchievement = achievementService.updateAchievement(id, achievementDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", updatedAchievement);
        response.put("message", "Achievement updated successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Delete an achievement
     * DELETE /api/achievements/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAchievement(@PathVariable Long id) {
        achievementService.deleteAchievement(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Achievement deleted successfully");
        return ResponseEntity.ok(response);
    }
}
