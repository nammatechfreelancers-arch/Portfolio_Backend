package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Certification;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.CertificationMapper;
import com.portfolio.nammatech.Model.CertificationDto;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Repository.CertificationRepository;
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
public class CertificationService {

    private final CertificationRepository certificationRepository;
    private final CertificationMapper certificationMapper;
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ResponseEntity<?> create(CertificationDto dto, MultipartFile certificate) {
        try {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            Certification entity = certificationMapper.toEntity(dto);
            entity.setUser(user);
            entity.setCreatedAt(LocalDateTime.now());
            if (certificate != null && !certificate.isEmpty())
                entity.setCertificateUrl(cloudinaryService.uploadFile(certificate, "certifications"));
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(certificationMapper.toDto(certificationRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            return ResponseEntity.ok(certificationMapper.toDtos(certificationRepository.findByUserId(userId)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Certification entity = certificationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Certification not found: " + id));
            return ResponseEntity.ok(certificationMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, CertificationDto dto, MultipartFile certificate) {
        try {
            Certification entity = certificationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Certification not found: " + id));
            certificationMapper.updateEntityFromDto(dto, entity);
            if (certificate != null && !certificate.isEmpty())
                entity.setCertificateUrl(cloudinaryService.uploadFile(certificate, "certifications"));
            entity.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(certificationMapper.toDto(certificationRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            certificationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Certification not found: " + id));
            certificationRepository.deleteById(id);
            return ResponseEntity.ok("Certification deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
