package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.ProjectDto;
import com.portfolio.nammatech.Service.ProjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.PROJECTS;

@RestController
@RequestMapping(PROJECTS)
@RequiredArgsConstructor
@Slf4j
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ProjectDto dto) {
        return projectService.create(dto);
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

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProjectDto dto) {
        return projectService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return projectService.delete(id);
    }
}
