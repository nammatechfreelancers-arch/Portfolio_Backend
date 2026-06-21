package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Project;
import com.portfolio.nammatech.Entity.Skill;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.ProjectMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.ProjectDto;
import com.portfolio.nammatech.Repository.ProjectRepository;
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
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;
    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ResponseEntity<?> create(ProjectDto dto, MultipartFile projectImage) {
        try {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            Set<Skill> skills = dto.getSkillIds() != null
                    ? skillRepository.findByIdIn(dto.getSkillIds()) : Set.of();
            Project entity = projectMapper.toEntity(dto);
            entity.setUser(user);
            entity.setSkills(skills);
            entity.setCreatedAt(LocalDateTime.now());
            if (projectImage != null && !projectImage.isEmpty())
                entity.setProjectImage(cloudinaryService.uploadFile(projectImage, "projects"));
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(projectMapper.toDto(projectRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            return ResponseEntity.ok(projectMapper.toDtos(projectRepository.findByUserId(userId)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getFeaturedByUserId(Long userId) {
        try {
            return ResponseEntity.ok(projectMapper.toDtos(projectRepository.findByUserIdAndFeatured(userId, true)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Project entity = projectRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Project not found: " + id));
            return ResponseEntity.ok(projectMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, ProjectDto dto, MultipartFile projectImage) {
        try {
            Project entity = projectRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Project not found: " + id));
            projectMapper.updateEntityFromDto(dto, entity);
            if (dto.getSkillIds() != null)
                entity.setSkills(skillRepository.findByIdIn(dto.getSkillIds()));
            if (projectImage != null && !projectImage.isEmpty())
                entity.setProjectImage(cloudinaryService.uploadFile(projectImage, "projects"));
            entity.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(projectMapper.toDto(projectRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            projectRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Project not found: " + id));
            projectRepository.deleteById(id);
            return ResponseEntity.ok("Project deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
