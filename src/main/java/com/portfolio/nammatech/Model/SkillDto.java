package com.portfolio.nammatech.Model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillDto {

    private Long id;

    private String skillName;

    private String skillCategory;

    private String skillLevel;

    private Double experienceYears;

    private String iconUrl;

    private Integer displayOrder;

    private Long userId;
}
