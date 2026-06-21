package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Profile;
import com.portfolio.nammatech.Mapper.*;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.PublicPortfolioResponse;
import com.portfolio.nammatech.Repository.*;
import com.portfolio.nammatech.Entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PublicPortfolioService {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final SocialLinkRepository socialLinkRepository;
    private final SkillRepository skillRepository;
    private final EducationRepository educationRepository;
    private final CertificationRepository certificationRepository;
    private final ExperienceRepository experienceRepository;
    private final ProjectRepository projectRepository;
    private final PortfolioSettingRepository portfolioSettingRepository;

    private final UserMapper userMapper;
    private final ProfileMapper profileMapper;
    private final SocialLinkMapper socialLinkMapper;
    private final SkillMapper skillMapper;
    private final EducationMapper educationMapper;
    private final CertificationMapper certificationMapper;
    private final ExperienceMapper experienceMapper;
    private final ProjectMapper projectMapper;
    private final PortfolioSettingMapper portfolioSettingMapper;

    @Transactional(readOnly = true)
    public ResponseEntity<?> getPortfolioByUserId(Long userId) {
        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Portfolio not found for user: " + userId));

            PublicPortfolioResponse response = new PublicPortfolioResponse();

            response.setUser(userMapper.toDto(user));

            profileRepository.findByUserId(userId).ifPresent(profile -> {
                response.setProfile(profileMapper.toDto(profile));
                response.setSocialLinks(socialLinkMapper.toDtos(socialLinkRepository.findByProfileId(profile.getId())));
            });

            response.setSkills(skillMapper.toDtos(skillRepository.findByUserId(userId)));
            response.setEducations(educationMapper.toDtos(educationRepository.findByUserId(userId)));
            response.setCertifications(certificationMapper.toDtos(certificationRepository.findByUserId(userId)));
            response.setExperiences(experienceMapper.toDtos(experienceRepository.findByUserId(userId)));
            response.setProjects(projectMapper.toDtos(projectRepository.findByUserId(userId)));

            portfolioSettingRepository.findByUserId(userId).ifPresent(setting ->
                    response.setPortfolioSetting(portfolioSettingMapper.toDto(setting)));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getPublicUserList() {
        try {
            List<User> users = userRepository.findAll();
            return ResponseEntity.ok(userMapper.toDtos(users));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
