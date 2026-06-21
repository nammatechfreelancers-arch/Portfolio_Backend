package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.ProjectDto;
import com.portfolio.nammatech.Service.ProjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.PROJECTS;

@RestController
@RequestMapping(PROJECTS)
@RequiredArgsConstructor
@Slf4j
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> create(
            @RequestPart("data") ProjectDto dto,
            @RequestPart(value = "projectImage", required = false) MultipartFile projectImage) {
        return projectService.create(dto, projectImage);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return projectService.getByUserId(userId);
    }

    @GetMapping("/user/{userId}/featured")
    public ResponseEntity<?> getFeaturedByUserId(@PathVariable Long userId) {
        return projectService.getFeaturedByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return projectService.getById(id);
    }

    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestPart("data") ProjectDto dto,
            @RequestPart(value = "projectImage", required = false) MultipartFile projectImage) {
        return projectService.update(id, dto, projectImage);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return projectService.delete(id);
    }
}
