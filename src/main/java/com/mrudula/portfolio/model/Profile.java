package com.mrudula.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Profile entity representing the developer's profile information.
 * Contains basic information like name, role, location, and social links.
 */
@Entity
@Table(name = "profile_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String role;

    private String location;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private String resumeUrl;

    private String linkedinUrl;

    private String githubUrl;

    private String emailAddress;

    private String profileImageUrl;

    @Column(columnDefinition = "TEXT")
    private String summary;

}
