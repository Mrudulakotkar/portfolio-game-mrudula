package com.mrudula.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Profile entity - used for API responses.
 * Transfers profile data between controller and frontend without exposing entity details.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDTO {

    private Long id;
    private String fullName;
    private String role;
    private String location;
    private String bio;
    private String resumeUrl;
    private String linkedinUrl;
    private String githubUrl;
    private String emailAddress;
    private String profileImageUrl;
    private String summary;

}
