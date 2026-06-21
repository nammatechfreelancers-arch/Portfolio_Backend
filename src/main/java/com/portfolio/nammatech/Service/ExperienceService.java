package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Experience;
import com.portfolio.nammatech.Entity.Skill;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.ExperienceMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.ExperienceDto;
import com.portfolio.nammatech.Repository.ExperienceRepository;
import com.portfolio.nammatech.Repository.SkillRepository;
import com.portfolio.nammatech.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final ExperienceMapper experienceMapper;
    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ResponseEntity<?> create(ExperienceDto dto, MultipartFile companyLogo) {
        try {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            Set<Skill> skills = dto.getSkillIds() != null
                    ? skillRepository.findByIdIn(dto.getSkillIds()) : Set.of();
            Experience entity = experienceMapper.toEntity(dto);
            entity.setUser(user);
            entity.setSkills(skills);
            entity.setCreatedAt(LocalDateTime.now());
            if (companyLogo != null && !companyLogo.isEmpty())
                entity.setCompanyLogo(cloudinaryService.uploadFile(companyLogo, "companies"));
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(experienceMapper.toDto(experienceRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            return ResponseEntity.ok(experienceMapper.toDtos(experienceRepository.findByUserId(userId)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Experience entity = experienceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Experience not found: " + id));
            return ResponseEntity.ok(experienceMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, ExperienceDto dto, MultipartFile companyLogo) {
        try {
            Experience entity = experienceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Experience not found: " + id));
            experienceMapper.updateEntityFromDto(dto, entity);
            if (dto.getSkillIds() != null)
                entity.setSkills(skillRepository.findByIdIn(dto.getSkillIds()));
            if (companyLogo != null && !companyLogo.isEmpty())
                entity.setCompanyLogo(cloudinaryService.uploadFile(companyLogo, "companies"));
            entity.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(experienceMapper.toDto(experienceRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            experienceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Experience not found: " + id));
            experienceRepository.deleteById(id);
            return ResponseEntity.ok("Experience deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
