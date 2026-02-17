package com.mrudula.portfolio.service;

import com.mrudula.portfolio.dto.AchievementDTO;
import com.mrudula.portfolio.exception.ResourceNotFoundException;
import com.mrudula.portfolio.model.Achievement;
import com.mrudula.portfolio.repository.AchievementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Achievement entity.
 * Contains business logic for certifications, awards, and accomplishments.
 */
@Service
public class AchievementService {

    @Autowired
    private AchievementRepository achievementRepository;

    /**
     * Get all achievements ordered by issue date (recent first)
     */
    public List<AchievementDTO> getAllAchievements() {
        return achievementRepository.findAllByOrderByIssueDateDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get achievements by type (CERTIFICATION, AWARD, BADGE, COURSE)
     */
    public List<AchievementDTO> getAchievementsByType(String type) {
        return achievementRepository.findByType(type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get achievement by ID
     */
    public AchievementDTO getAchievementById(Long id) {
        Achievement achievement = achievementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Achievement", "id", id));
        return convertToDTO(achievement);
    }

    /**
     * Create a new achievement
     */
    public AchievementDTO createAchievement(AchievementDTO achievementDTO) {
        Achievement achievement = convertToEntity(achievementDTO);
        Achievement savedAchievement = achievementRepository.save(achievement);
        return convertToDTO(savedAchievement);
    }

    /**
     * Update an existing achievement
     */
    public AchievementDTO updateAchievement(Long id, AchievementDTO achievementDTO) {
        Achievement achievement = achievementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Achievement", "id", id));
        
        if (achievementDTO.getTitle() != null) achievement.setTitle(achievementDTO.getTitle());
        if (achievementDTO.getIssuer() != null) achievement.setIssuer(achievementDTO.getIssuer());
        if (achievementDTO.getIssueDate() != null) achievement.setIssueDate(achievementDTO.getIssueDate());
        if (achievementDTO.getCredentialUrl() != null) achievement.setCredentialUrl(achievementDTO.getCredentialUrl());
        if (achievementDTO.getDescription() != null) achievement.setDescription(achievementDTO.getDescription());
        if (achievementDTO.getType() != null) achievement.setType(achievementDTO.getType());
        if (achievementDTO.getPriority() != null) achievement.setPriority(achievementDTO.getPriority());
        
        Achievement updatedAchievement = achievementRepository.save(achievement);
        return convertToDTO(updatedAchievement);
    }

    /**
     * Delete an achievement
     */
    public void deleteAchievement(Long id) {
        if (!achievementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Achievement", "id", id);
        }
        achievementRepository.deleteById(id);
    }

    private AchievementDTO convertToDTO(Achievement achievement) {
        return new AchievementDTO(
                achievement.getId(),
                achievement.getTitle(),
                achievement.getIssuer(),
                achievement.getIssueDate(),
                achievement.getCredentialUrl(),
                achievement.getDescription(),
                achievement.getType(),
                achievement.getPriority()
        );
    }

    private Achievement convertToEntity(AchievementDTO achievementDTO) {
        Achievement achievement = new Achievement();
        achievement.setTitle(achievementDTO.getTitle());
        achievement.setIssuer(achievementDTO.getIssuer());
        achievement.setIssueDate(achievementDTO.getIssueDate());
        achievement.setCredentialUrl(achievementDTO.getCredentialUrl());
        achievement.setDescription(achievementDTO.getDescription());
        achievement.setType(achievementDTO.getType());
        achievement.setPriority(achievementDTO.getPriority());
        return achievement;
    }
}
