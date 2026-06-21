package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Education;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.EducationMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.EducationDto;
import com.portfolio.nammatech.Repository.EducationRepository;
import com.portfolio.nammatech.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class EducationService {

    private final EducationRepository educationRepository;
    private final EducationMapper educationMapper;
    private final UserRepository userRepository;

    @Transactional
    public ResponseEntity<?> create(EducationDto dto) {
        try {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            Education entity = educationMapper.toEntity(dto);
            entity.setUser(user);
            entity.setCreatedAt(LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.CREATED).body(educationMapper.toDto(educationRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            return ResponseEntity.ok(educationMapper.toDtos(educationRepository.findByUserId(userId)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Education entity = educationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Education not found: " + id));
            return ResponseEntity.ok(educationMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, EducationDto dto) {
        try {
            Education entity = educationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Education not found: " + id));
            educationMapper.updateEntityFromDto(dto, entity);
            entity.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(educationMapper.toDto(educationRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            educationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Education not found: " + id));
            educationRepository.deleteById(id);
            return ResponseEntity.ok("Education deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
