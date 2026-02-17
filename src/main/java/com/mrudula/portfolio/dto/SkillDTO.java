package com.mrudula.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Skill entity - used for API responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkillDTO {

    private Long id;
    private String skillName;
    private String category;
    private String proficiencyLevel;
    private Integer yearsOfExperience;
    private String description;

}
