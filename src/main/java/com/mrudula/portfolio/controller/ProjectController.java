package com.mrudula.portfolio.controller;

import com.mrudula.portfolio.dto.ProjectDTO;
import com.mrudula.portfolio.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Projects endpoints.
 * Handles all project portfolio-related API requests.
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    /**
     * Get all projects
     * GET /api/projects
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllProjects() {
        List<ProjectDTO> projects = projectService.getAllProjects();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", projects);
        response.put("message", "Projects retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Get project by ID
     * GET /api/projects/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProjectById(@PathVariable Long id) {
        ProjectDTO project = projectService.getProjectById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", project);
        response.put("message", "Project retrieved successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new project
     * POST /api/projects
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createProject(@RequestBody ProjectDTO projectDTO) {
        ProjectDTO createdProject = projectService.createProject(projectDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", createdProject);
        response.put("message", "Project created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Update an existing project
     * PUT /api/projects/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProject(
            @PathVariable Long id,
            @RequestBody ProjectDTO projectDTO) {
        ProjectDTO updatedProject = projectService.updateProject(id, projectDTO);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", updatedProject);
        response.put("message", "Project updated successfully");
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a project
     * DELETE /api/projects/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Project deleted successfully");
        return ResponseEntity.ok(response);
    }
}
