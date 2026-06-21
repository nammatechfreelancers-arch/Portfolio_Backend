package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.PortfolioSetting;
import com.portfolio.nammatech.Entity.User;
import com.portfolio.nammatech.Mapper.PortfolioSettingMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.PortfolioSettingDto;
import com.portfolio.nammatech.Repository.PortfolioSettingRepository;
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
public class PortfolioSettingService {

    private final PortfolioSettingRepository portfolioSettingRepository;
    private final PortfolioSettingMapper portfolioSettingMapper;
    private final UserRepository userRepository;

    @Transactional
    public ResponseEntity<?> create(PortfolioSettingDto dto) {
        try {
            if (portfolioSettingRepository.existsByUserId(dto.getUserId())) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new ErrorResponse(LocalDateTime.now(), "Portfolio settings already exist for this user", true));
            }
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUserId()));
            PortfolioSetting entity = portfolioSettingMapper.toEntity(dto);
            entity.setUser(user);
            entity.setCreatedAt(LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(portfolioSettingMapper.toDto(portfolioSettingRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByUserId(Long userId) {
        try {
            PortfolioSetting entity = portfolioSettingRepository.findByUserId(userId)
                    .orElseThrow(() -> new RuntimeException("Portfolio settings not found for user: " + userId));
            return ResponseEntity.ok(portfolioSettingMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            PortfolioSetting entity = portfolioSettingRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Portfolio settings not found: " + id));
            return ResponseEntity.ok(portfolioSettingMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, PortfolioSettingDto dto) {
        try {
            PortfolioSetting entity = portfolioSettingRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Portfolio settings not found: " + id));
            portfolioSettingMapper.updateEntityFromDto(dto, entity);
            entity.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(portfolioSettingMapper.toDto(portfolioSettingRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            portfolioSettingRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Portfolio settings not found: " + id));
            portfolioSettingRepository.deleteById(id);
            return ResponseEntity.ok("Portfolio settings deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
