package com.mrudula.portfolio.controller;

import com.mrudula.portfolio.dto.SkillDTO;
import com.mrudula.portfolio.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Skills endpoints.
 * Handles all skill-related API requests.
 */
@RestController
@RequestMapping("/api/skills")
public class SkillController {

    @Autowired
    private SkillService skillService;

    /**
     * Get all skills
     * GET /api/skills
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllSkills() {
        List<SkillDTO> skills = skillService.getAllSkills();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", skills);
        response.put("message", "Skills retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get skills by category
     * GET /api/skills/category/{category}
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<Map<String, Object>> getSkillsByCategory(@PathVariable String category) {
        List<SkillDTO> skills = skillService.getSkillsByCategory(category);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", skills);
        response.put("message", "Skills retrieved by category");
        return ResponseEntity.ok(response);
    }

    /**
     * Get skills by proficiency level
     * GET /api/skills/proficiency/{level}
     */
    @GetMapping("/proficiency/{level}")
    public ResponseEntity<Map<String, Object>> getSkillsByProficiency(@PathVariable String level) {
        List<SkillDTO> skills = skillService.getSkillsByProficiency(level);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", skills);
        response.put("message", "Skills retrieved by proficiency level");
        return ResponseEntity.ok(response);
    }

    /**
     * Get skill by ID
     * GET /api/skills/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getSkillById(@PathVariable Long id) {
        SkillDTO skill = skillService.getSkillById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", skill);
        response.put("message", "Skill retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new skill
     * POST /api/skills
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createSkill(@RequestBody SkillDTO skillDTO) {
        SkillDTO createdSkill = skillService.createSkill(skillDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", createdSkill);
        response.put("message", "Skill created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Update an existing skill
     * PUT /api/skills/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateSkill(
            @PathVariable Long id,
            @RequestBody SkillDTO skillDTO) {
        SkillDTO updatedSkill = skillService.updateSkill(id, skillDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", updatedSkill);
        response.put("message", "Skill updated successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a skill
     * DELETE /api/skills/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteSkill(@PathVariable Long id) {
        skillService.deleteSkill(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Skill deleted successfully");
        return ResponseEntity.ok(response);
    }
}
