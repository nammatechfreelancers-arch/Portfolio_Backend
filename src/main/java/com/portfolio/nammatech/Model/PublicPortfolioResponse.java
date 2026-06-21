package com.portfolio.nammatech.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PublicPortfolioResponse {

    private UserDto user;
    private ProfileDto profile;
    private List<SocialLinkDto> socialLinks;
    private List<SkillDto> skills;
    private List<EducationDto> educations;
    private List<CertificationDto> certifications;
    private List<ExperienceDto> experiences;
    private List<ProjectDto> projects;
    private PortfolioSettingDto portfolioSetting;
}
