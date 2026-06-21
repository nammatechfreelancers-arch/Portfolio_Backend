package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.Role;
import com.portfolio.nammatech.Mapper.RoleMapper;
import com.portfolio.nammatech.Model.ErrorResponse;
import com.portfolio.nammatech.Model.RoleDto;
import com.portfolio.nammatech.Repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Transactional
    public ResponseEntity<?> create(RoleDto dto) {
        try {
            Role saved = roleRepository.save(roleMapper.toEntity(dto));
            return ResponseEntity.status(HttpStatus.CREATED).body(roleMapper.toDto(saved));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getAll() {
        try {
            List<Role> roles = roleRepository.findAll();
            return ResponseEntity.ok(roleMapper.toDtos(roles));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> getById(Long id) {
        try {
            Role role = roleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + id));
            return ResponseEntity.ok(roleMapper.toDto(role));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> update(Long id, RoleDto dto) {
        try {
            Role role = roleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + id));
            roleMapper.updateEntityFromDto(dto, role);
            return ResponseEntity.ok(roleMapper.toDto(roleRepository.save(role)));
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }

    @Transactional
    public ResponseEntity<?> delete(Long id) {
        try {
            roleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + id));
            roleRepository.deleteById(id);
            return ResponseEntity.ok("Role deleted successfully");
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(LocalDateTime.now(), e.getMessage(), true));
        }
    }
}
