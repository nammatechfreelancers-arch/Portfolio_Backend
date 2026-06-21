package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.EducationDto;
import com.portfolio.nammatech.Service.EducationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.EDUCATIONS;

@RestController
@RequestMapping(EDUCATIONS)
@RequiredArgsConstructor
@Slf4j
public class EducationController {

    private final EducationService educationService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody EducationDto dto) {
        return educationService.create(dto);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return educationService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return educationService.getById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody EducationDto dto) {
        return educationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return educationService.delete(id);
    }
}
