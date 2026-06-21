package com.portfolio.nammatech.Model;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceDto {

    private Long id;

    private String roleName;

    private String companyName;

    private String industryName;

    private String companyLogo;

    private String employmentType;

    private Boolean currentlyWorking;

    private LocalDate startDate;

    private LocalDate endDate;

    private String workDescription1;

    private String workDescription2;

    private String workDescription3;

    private String workDescription4;

    private Long userId;

    private Set<Long> skillIds;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
