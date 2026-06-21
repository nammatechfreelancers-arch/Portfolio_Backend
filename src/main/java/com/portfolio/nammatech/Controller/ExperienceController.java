package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.ExperienceDto;
import com.portfolio.nammatech.Service.ExperienceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.EXPERIENCES;

@RestController
@RequestMapping(EXPERIENCES)
@RequiredArgsConstructor
@Slf4j
public class ExperienceController {

    private final ExperienceService experienceService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ExperienceDto dto) {
        return experienceService.create(dto);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return experienceService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return experienceService.getById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ExperienceDto dto) {
        return experienceService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return experienceService.delete(id);
    }
}
