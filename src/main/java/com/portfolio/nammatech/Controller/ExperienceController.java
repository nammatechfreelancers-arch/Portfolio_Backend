package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.ExperienceDto;
import com.portfolio.nammatech.Service.ExperienceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.EXPERIENCES;

@RestController
@RequestMapping(EXPERIENCES)
@RequiredArgsConstructor
@Slf4j
public class ExperienceController {

    private final ExperienceService experienceService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> create(
            @RequestPart("data") ExperienceDto dto,
            @RequestPart(value = "companyLogo", required = false) MultipartFile companyLogo) {
        return experienceService.create(dto, companyLogo);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return experienceService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return experienceService.getById(id);
    }

    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestPart("data") ExperienceDto dto,
            @RequestPart(value = "companyLogo", required = false) MultipartFile companyLogo) {
        return experienceService.update(id, dto, companyLogo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return experienceService.delete(id);
    }
}
