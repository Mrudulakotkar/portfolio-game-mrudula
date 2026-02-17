package com.mrudula.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Experience entity representing work experience.
 * Tracks employment history with company, position, duration, and technologies used.
 */
@Entity
@Table(name = "experience")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String position;

    private LocalDate startDate;

    private LocalDate endDate;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Boolean isCurrentJob;

    /**
     * Comma-separated technologies or JSON format
     */
    @Column(columnDefinition = "TEXT")
    private String technologies;

    private String location;

}
