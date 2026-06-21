package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Profile;
import com.portfolio.nammatech.Entity.SocialLink;
import com.portfolio.nammatech.Mapper.SocialLinkMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.SocialLinkDto;
import com.portfolio.nammatech.Repository.ProfileRepository;
import com.portfolio.nammatech.Repository.SocialLinkRepository;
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
public class SocialLinkService {

    private final SocialLinkRepository socialLinkRepository;
    private final SocialLinkMapper socialLinkMapper;
    private final ProfileRepository profileRepository;

    @Transactional
    public ResponseEntity<?> create(SocialLinkDto dto) {
        try {
            Profile profile = profileRepository.findById(dto.getProfileId())
                    .orElseThrow(() -> new RuntimeException("Profile not found: " + dto.getProfileId()));
            SocialLink entity = socialLinkMapper.toEntity(dto);
            entity.setProfile(profile);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(socialLinkMapper.toDto(socialLinkRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByProfileId(Long profileId) {
        try {
            return ResponseEntity.ok(socialLinkMapper.toDtos(socialLinkRepository.findByProfileId(profileId)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            SocialLink entity = socialLinkRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("SocialLink not found: " + id));
            return ResponseEntity.ok(socialLinkMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, SocialLinkDto dto) {
        try {
            SocialLink entity = socialLinkRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("SocialLink not found: " + id));
            socialLinkMapper.updateEntityFromDto(dto, entity);
            return ResponseEntity.ok(socialLinkMapper.toDto(socialLinkRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            socialLinkRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("SocialLink not found: " + id));
            socialLinkRepository.deleteById(id);
            return ResponseEntity.ok("Social link deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
