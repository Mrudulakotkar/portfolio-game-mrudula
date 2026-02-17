package com.mrudula.portfolio.service;

import com.mrudula.portfolio.dto.ProjectDTO;
import com.mrudula.portfolio.exception.ResourceNotFoundException;
import com.mrudula.portfolio.model.Project;
import com.mrudula.portfolio.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Project entity.
 * Contains business logic for project portfolio operations.
 */
@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    /**
     * Get all projects ordered by priority
     */
    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAllByOrderByPriorityAsc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get project by ID
     */
    public ProjectDTO getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
        return convertToDTO(project);
    }

    /**
     * Create a new project
     */
    public ProjectDTO createProject(ProjectDTO projectDTO) {
        Project project = convertToEntity(projectDTO);
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }

    /**
     * Update an existing project
     */
    public ProjectDTO updateProject(Long id, ProjectDTO projectDTO) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
        
        if (projectDTO.getProjectName() != null) project.setProjectName(projectDTO.getProjectName());
        if (projectDTO.getDescription() != null) project.setDescription(projectDTO.getDescription());
        if (projectDTO.getTechnologies() != null) project.setTechnologies(projectDTO.getTechnologies());
        if (projectDTO.getStartDate() != null) project.setStartDate(projectDTO.getStartDate());
        if (projectDTO.getEndDate() != null) project.setEndDate(projectDTO.getEndDate());
        if (projectDTO.getGithubUrl() != null) project.setGithubUrl(projectDTO.getGithubUrl());
        if (projectDTO.getDemoUrl() != null) project.setDemoUrl(projectDTO.getDemoUrl());
        if (projectDTO.getImageUrl() != null) project.setImageUrl(projectDTO.getImageUrl());
        if (projectDTO.getKeyAchievements() != null) project.setKeyAchievements(projectDTO.getKeyAchievements());
        if (projectDTO.getPriority() != null) project.setPriority(projectDTO.getPriority());
        
        Project updatedProject = projectRepository.save(project);
        return convertToDTO(updatedProject);
    }

    /**
     * Delete a project
     */
    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project", "id", id);
        }
        projectRepository.deleteById(id);
    }

    private ProjectDTO convertToDTO(Project project) {
        return new ProjectDTO(
                project.getId(),
                project.getProjectName(),
                project.getDescription(),
                project.getTechnologies(),
                project.getStartDate(),
                project.getEndDate(),
                project.getGithubUrl(),
                project.getDemoUrl(),
                project.getImageUrl(),
                project.getKeyAchievements(),
                project.getPriority()
        );
    }

    private Project convertToEntity(ProjectDTO projectDTO) {
        Project project = new Project();
        project.setProjectName(projectDTO.getProjectName());
        project.setDescription(projectDTO.getDescription());
        project.setTechnologies(projectDTO.getTechnologies());
        project.setStartDate(projectDTO.getStartDate());
        project.setEndDate(projectDTO.getEndDate());
        project.setGithubUrl(projectDTO.getGithubUrl());
        project.setDemoUrl(projectDTO.getDemoUrl());
        project.setImageUrl(projectDTO.getImageUrl());
        project.setKeyAchievements(projectDTO.getKeyAchievements());
        project.setPriority(projectDTO.getPriority());
        return project;
    }
}
