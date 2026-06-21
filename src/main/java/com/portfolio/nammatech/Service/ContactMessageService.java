package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.ContactMessage;
import com.portfolio.nammatech.Mapper.ContactMessageMapper;
import com.portfolio.nammatech.Model.ContactMessageDto;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Repository.ContactMessageRepository;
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
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;
    private final ContactMessageMapper contactMessageMapper;

    @Transactional
    public ResponseEntity<?> create(ContactMessageDto dto) {
        try {
            ContactMessage entity = contactMessageMapper.toEntity(dto);
            entity.setStatus("UNREAD");
            entity.setCreatedAt(LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(contactMessageMapper.toDto(contactMessageRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(contactMessageMapper.toDtos(contactMessageRepository.findAll()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getByStatus(String status) {
        try {
            return ResponseEntity.ok(contactMessageMapper.toDtos(contactMessageRepository.findByStatus(status)));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            ContactMessage entity = contactMessageRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Message not found: " + id));
            return ResponseEntity.ok(contactMessageMapper.toDto(entity));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> updateStatus(Long id, String status) {
        try {
            ContactMessage entity = contactMessageRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Message not found: " + id));
            entity.setStatus(status);
            if ("REPLIED".equalsIgnoreCase(status)) {
                entity.setRepliedAt(LocalDateTime.now());
            }
            return ResponseEntity.ok(contactMessageMapper.toDto(contactMessageRepository.save(entity)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            contactMessageRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Message not found: " + id));
            contactMessageRepository.deleteById(id);
            return ResponseEntity.ok("Message deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
