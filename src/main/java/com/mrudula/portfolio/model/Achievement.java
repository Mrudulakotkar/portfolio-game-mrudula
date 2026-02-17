package com.mrudula.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Achievement entity representing certifications, awards, and accomplishments.
 * Tracks achievements with issuer, date, type, and credential link.
 */
@Entity
@Table(name = "achievements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Achievement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String issuer;

    private LocalDate issueDate;

    private String credentialUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Type of achievement: CERTIFICATION, AWARD, BADGE, COURSE
     */
    private String type;

    private Integer priority;

}
