package com.portfolio.nammatech.Model;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDto {

    private Long id;

    private String projectName;

    private String projectDescription;

    private String projectImage;

    private String projectCategory;

    private String projectLink;

    private String githubCodeLink;

    private Boolean featured;

    private String projectStatus;

    private LocalDate startDate;

    private LocalDate endDate;

    private Integer displayOrder;

    private Long userId;

    private Set<Long> skillIds;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}