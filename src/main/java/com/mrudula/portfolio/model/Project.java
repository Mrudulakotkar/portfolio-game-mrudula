package com.mrudula.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Project entity representing portfolio projects.
 * Contains project details including description, technologies used, and links.
 */
@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String projectName;

    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Comma-separated technologies or JSON format
     */
    @Column(columnDefinition = "TEXT")
    private String technologies;

    private LocalDate startDate;

    private LocalDate endDate;

    private String githubUrl;

    private String demoUrl;

    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String keyAchievements;

    private Integer priority;

}
