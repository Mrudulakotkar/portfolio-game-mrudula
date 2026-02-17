package com.mrudula.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Skill entity representing technical skills.
 * Includes proficiency level and years of experience for each skill.
 */
@Entity
@Table(name = "skills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String skillName;

    /**
     * Category of skill: BACKEND, FRONTEND, CLOUD, DATABASE, TOOLS
     */
    private String category;

    /**
     * Proficiency level: BEGINNER, INTERMEDIATE, ADVANCED, EXPERT
     */
    private String proficiencyLevel;

    private Integer yearsOfExperience;

    @Column(columnDefinition = "TEXT")
    private String description;

}
