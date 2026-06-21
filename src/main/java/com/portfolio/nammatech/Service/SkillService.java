package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Skill;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.SkillMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.SkillDto;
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

@Service
@RequiredArgsConstructor
@Slf4j
public class SkillService {

    private final SkillRepository skillRepository;
    private final SkillMapper skillMapper;
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ResponseEntity<?> create(SkillDto dto, MultipartFile icon) {
        try {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            Skill entity = skillMapper.toEntity(dto);
            entity.setUser(user);
            entity.setCreatedAt(LocalDateTime.now());
            if (icon != null && !icon.isEmpty())
                entity.setIconUrl(cloudinaryService.uploadFile(icon, "skills"));
            return ResponseEntity.status(HttpStatus.CREATED).body(skillMapper.toDto(skillRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            return ResponseEntity.ok(skillMapper.toDtos(skillRepository.findByUserId(userId)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Skill entity = skillRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Skill not found: " + id));
            return ResponseEntity.ok(skillMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, SkillDto dto, MultipartFile icon) {
        try {
            Skill entity = skillRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Skill not found: " + id));
            skillMapper.updateEntityFromDto(dto, entity);
            if (icon != null && !icon.isEmpty())
                entity.setIconUrl(cloudinaryService.uploadFile(icon, "skills"));
            entity.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(skillMapper.toDto(skillRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            skillRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Skill not found: " + id));
            skillRepository.deleteById(id);
            return ResponseEntity.ok("Skill deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
