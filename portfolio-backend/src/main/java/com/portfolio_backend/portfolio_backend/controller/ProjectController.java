package com.portfolio_backend.portfolio_backend.controller;

import com.portfolio_backend.portfolio_backend.entity.Project;
import com.portfolio_backend.portfolio_backend.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
        Project created = projectService.createProject(project);
        return ResponseEntity.created(URI.create("/api/projects/" + created.getId())).body(created);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Project>> createProjects(@Valid @RequestBody List<Project> projects) {
        List<Project> saved = projectService.saveProjects(projects);
        return ResponseEntity.created(URI.create("/api/projects")).body(saved);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllProjects() {
        projectService.deleteAllProjects();
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectById(@PathVariable Long id) {
        projectService.deleteProjectById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id, @RequestBody Project updates) {
        Project updated = projectService.updateProject(id, updates);
        return ResponseEntity.ok(updated);
    }
}
