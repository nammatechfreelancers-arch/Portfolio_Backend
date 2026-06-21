package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.CertificationDto;
import com.portfolio.nammatech.Service.CertificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.CERTIFICATIONS;

@RestController
@RequestMapping(CERTIFICATIONS)
@RequiredArgsConstructor
@Slf4j
public class CertificationController {

    private final CertificationService certificationService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> create(
            @RequestPart("data") CertificationDto dto,
            @RequestPart(value = "certificate", required = false) MultipartFile certificate) {
        return certificationService.create(dto, certificate);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return certificationService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return certificationService.getById(id);
    }

    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestPart("data") CertificationDto dto,
            @RequestPart(value = "certificate", required = false) MultipartFile certificate) {
        return certificationService.update(id, dto, certificate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return certificationService.delete(id);
    }
}
