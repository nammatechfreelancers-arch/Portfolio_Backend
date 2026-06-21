package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.CertificationDto;
import com.portfolio.nammatech.Service.CertificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.CERTIFICATIONS;

@RestController
@RequestMapping(CERTIFICATIONS)
@RequiredArgsConstructor
@Slf4j
public class CertificationController {

    private final CertificationService certificationService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CertificationDto dto) {
        return certificationService.create(dto);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return certificationService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return certificationService.getById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CertificationDto dto) {
        return certificationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return certificationService.delete(id);
    }
}
