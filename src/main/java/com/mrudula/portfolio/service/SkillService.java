package com.mrudula.portfolio.service;

import com.mrudula.portfolio.dto.SkillDTO;
import com.mrudula.portfolio.exception.ResourceNotFoundException;
import com.mrudula.portfolio.model.Skill;
import com.mrudula.portfolio.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for Skill entity.
 * Contains business logic for skill operations.
 */
@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    /**
     * Get all skills
     */
    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get skills by category
     */
    public List<SkillDTO> getSkillsByCategory(String category) {
        return skillRepository.findByCategory(category).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get skills by proficiency level
     */
    public List<SkillDTO> getSkillsByProficiency(String proficiency) {
        return skillRepository.findByProficiencyLevel(proficiency).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get skill by ID
     */
    public SkillDTO getSkillById(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", id));
        return convertToDTO(skill);
    }

    /**
     * Create a new skill
     */
    public SkillDTO createSkill(SkillDTO skillDTO) {
        Skill skill = convertToEntity(skillDTO);
        Skill savedSkill = skillRepository.save(skill);
        return convertToDTO(savedSkill);
    }

    /**
     * Update an existing skill
     */
    public SkillDTO updateSkill(Long id, SkillDTO skillDTO) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", "id", id));
        
        if (skillDTO.getSkillName() != null) skill.setSkillName(skillDTO.getSkillName());
        if (skillDTO.getCategory() != null) skill.setCategory(skillDTO.getCategory());
        if (skillDTO.getProficiencyLevel() != null) skill.setProficiencyLevel(skillDTO.getProficiencyLevel());
        if (skillDTO.getYearsOfExperience() != null) skill.setYearsOfExperience(skillDTO.getYearsOfExperience());
        if (skillDTO.getDescription() != null) skill.setDescription(skillDTO.getDescription());
        
        Skill updatedSkill = skillRepository.save(skill);
        return convertToDTO(updatedSkill);
    }

    /**
     * Delete a skill
     */
    public void deleteSkill(Long id) {
        if (!skillRepository.existsById(id)) {
            throw new ResourceNotFoundException("Skill", "id", id);
        }
        skillRepository.deleteById(id);
    }

    private SkillDTO convertToDTO(Skill skill) {
        return new SkillDTO(
                skill.getId(),
                skill.getSkillName(),
                skill.getCategory(),
                skill.getProficiencyLevel(),
                skill.getYearsOfExperience(),
                skill.getDescription()
        );
    }

    private Skill convertToEntity(SkillDTO skillDTO) {
        Skill skill = new Skill();
        skill.setSkillName(skillDTO.getSkillName());
        skill.setCategory(skillDTO.getCategory());
        skill.setProficiencyLevel(skillDTO.getProficiencyLevel());
        skill.setYearsOfExperience(skillDTO.getYearsOfExperience());
        skill.setDescription(skillDTO.getDescription());
        return skill;
    }
}
