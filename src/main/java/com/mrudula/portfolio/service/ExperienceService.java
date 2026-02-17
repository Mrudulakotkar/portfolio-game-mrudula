package com.mrudula.portfolio.service;

import com.mrudula.portfolio.dto.ExperienceDTO;
import com.mrudula.portfolio.exception.ResourceNotFoundException;
import com.mrudula.portfolio.model.Experience;
import com.mrudula.portfolio.repository.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Experience entity.
 * Contains business logic for work experience operations.
 */
@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    /**
     * Get all experiences
     */
    public List<ExperienceDTO> getAllExperiences() {
        return experienceRepository.findAllByOrderByStartDateDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get experience by ID
     */
    public ExperienceDTO getExperienceById(Long id) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experience", "id", id));
        return convertToDTO(experience);
    }

    /**
     * Get current job
     */
    public List<ExperienceDTO> getCurrentJobs() {
        return experienceRepository.findByIsCurrentJobOrderByStartDateDesc(true).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Create a new experience
     */
    public ExperienceDTO createExperience(ExperienceDTO experienceDTO) {
        Experience experience = convertToEntity(experienceDTO);
        Experience savedExperience = experienceRepository.save(experience);
        return convertToDTO(savedExperience);
    }

    /**
     * Update an existing experience
     */
    public ExperienceDTO updateExperience(Long id, ExperienceDTO experienceDTO) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experience", "id", id));
        
        if (experienceDTO.getCompanyName() != null) experience.setCompanyName(experienceDTO.getCompanyName());
        if (experienceDTO.getPosition() != null) experience.setPosition(experienceDTO.getPosition());
        if (experienceDTO.getStartDate() != null) experience.setStartDate(experienceDTO.getStartDate());
        if (experienceDTO.getEndDate() != null) experience.setEndDate(experienceDTO.getEndDate());
        if (experienceDTO.getDescription() != null) experience.setDescription(experienceDTO.getDescription());
        if (experienceDTO.getIsCurrentJob() != null) experience.setIsCurrentJob(experienceDTO.getIsCurrentJob());
        if (experienceDTO.getTechnologies() != null) experience.setTechnologies(experienceDTO.getTechnologies());
        if (experienceDTO.getLocation() != null) experience.setLocation(experienceDTO.getLocation());
        
        Experience updatedExperience = experienceRepository.save(experience);
        return convertToDTO(updatedExperience);
    }

    /**
     * Delete an experience
     */
    public void deleteExperience(Long id) {
        if (!experienceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Experience", "id", id);
        }
        experienceRepository.deleteById(id);
    }

    private ExperienceDTO convertToDTO(Experience experience) {
        return new ExperienceDTO(
                experience.getId(),
                experience.getCompanyName(),
                experience.getPosition(),
                experience.getStartDate(),
                experience.getEndDate(),
                experience.getDescription(),
                experience.getIsCurrentJob(),
                experience.getTechnologies(),
                experience.getLocation()
        );
    }

    private Experience convertToEntity(ExperienceDTO experienceDTO) {
        Experience experience = new Experience();
        experience.setCompanyName(experienceDTO.getCompanyName());
        experience.setPosition(experienceDTO.getPosition());
        experience.setStartDate(experienceDTO.getStartDate());
        experience.setEndDate(experienceDTO.getEndDate());
        experience.setDescription(experienceDTO.getDescription());
        experience.setIsCurrentJob(experienceDTO.getIsCurrentJob());
        experience.setTechnologies(experienceDTO.getTechnologies());
        experience.setLocation(experienceDTO.getLocation());
        return experience;
    }
}
