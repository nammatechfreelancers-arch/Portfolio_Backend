package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.SkillDto;
import com.portfolio.nammatech.Service.SkillService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.SKILLS;

@RestController
@RequestMapping(SKILLS)
@RequiredArgsConstructor
@Slf4j
public class SkillController {

    private final SkillService skillService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> create(
            @RequestPart("data") SkillDto dto,
            @RequestPart(value = "icon", required = false) MultipartFile icon) {
        return skillService.create(dto, icon);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return skillService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return skillService.getById(id);
    }

    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestPart("data") SkillDto dto,
            @RequestPart(value = "icon", required = false) MultipartFile icon) {
        return skillService.update(id, dto, icon);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return skillService.delete(id);
    }
}
