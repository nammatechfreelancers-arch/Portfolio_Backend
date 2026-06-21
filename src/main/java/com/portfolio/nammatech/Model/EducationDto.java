package com.portfolio.nammatech.Model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EducationDto {

    private Long id;

    private String degreeName;

    private String institutionName;

    private String institutionLogo;

    private String branch;

    private Double cgpa;

    private Double cgpaOutOf;

    private Integer startYear;

    private Integer endYear;

    private Integer passedOutYear;

    private String courseDescription1;

    private String courseDescription2;

    private Long userId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
