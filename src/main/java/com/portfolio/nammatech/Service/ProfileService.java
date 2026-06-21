package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Profile;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.ProfileMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.ProfileDto;
import com.portfolio.nammatech.Repository.ProfileRepository;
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
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ResponseEntity<?> create(ProfileDto dto, MultipartFile profileImage, MultipartFile coverImage, MultipartFile resume) {
        try {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            if (profileRepository.existsByUserId(dto.getUserId())) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new ErrorResponse(LocalDateTime.now(), "Profile already exists for this user", true));
            }
            Profile profile = profileMapper.toEntity(dto);
            profile.setUser(user);
            profile.setCreatedAt(LocalDateTime.now());
            if (profileImage != null && !profileImage.isEmpty())
                profile.setProfileImage(cloudinaryService.uploadFile(profileImage, "profiles"));
            if (coverImage != null && !coverImage.isEmpty())
                profile.setCoverImage(cloudinaryService.uploadFile(coverImage, "covers"));
            if (resume != null && !resume.isEmpty())
                profile.setResumeUrl(cloudinaryService.uploadFile(resume, "resumes"));
            return ResponseEntity.status(HttpStatus.CREATED).body(profileMapper.toDto(profileRepository.save(profile)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            Profile profile = profileRepository.findByUserId(userId)
                    .orElseThrow(() -> new RuntimeException("Profile not found for user: " + userId));
            return ResponseEntity.ok(profileMapper.toDto(profile));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Profile profile = profileRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Profile not found: " + id));
            return ResponseEntity.ok(profileMapper.toDto(profile));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, ProfileDto dto, MultipartFile profileImage, MultipartFile coverImage, MultipartFile resume) {
        try {
            Profile profile = profileRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Profile not found: " + id));
            profileMapper.updateEntityFromDto(dto, profile);
            if (profileImage != null && !profileImage.isEmpty())
                profile.setProfileImage(cloudinaryService.uploadFile(profileImage, "profiles"));
            if (coverImage != null && !coverImage.isEmpty())
                profile.setCoverImage(cloudinaryService.uploadFile(coverImage, "covers"));
            if (resume != null && !resume.isEmpty())
                profile.setResumeUrl(cloudinaryService.uploadFile(resume, "resumes"));
            profile.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(profileMapper.toDto(profileRepository.save(profile)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            profileRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Profile not found: " + id));
            profileRepository.deleteById(id);
            return ResponseEntity.ok("Profile deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
