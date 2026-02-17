package com.mrudula.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * DTO for Achievement entity - used for API responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchievementDTO {

    private Long id;
    private String title;
    private String issuer;
    private LocalDate issueDate;
    private String credentialUrl;
    private String description;
    private String type;
    private Integer priority;

}
