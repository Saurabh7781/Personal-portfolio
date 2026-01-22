package com.portfolio_backend.portfolio_backend.service;

import com.portfolio_backend.portfolio_backend.entity.Project;
import com.portfolio_backend.portfolio_backend.exceptions.ResourceNotFoundException;
import com.portfolio_backend.portfolio_backend.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    public Project createProject(Project project) {
        project.setId(null);
        return projectRepository.save(project);
    }

    public List<Project> saveProjects(List<Project> projects) {
        projects.forEach(p -> p.setId(null));
        return projectRepository.saveAll(projects);
    }

    public void deleteAllProjects() {
        projectRepository.deleteAll();
    }

    public void deleteProjectById(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project not found with id: " + id);
        }
        projectRepository.deleteById(id);
    }

    public Project updateProject(Long id, Project updates) {
        Project existing = getProjectById(id);

        // Update only provided fields (partial update semantics)
        if (updates.getTitle() != null) existing.setTitle(updates.getTitle());
        if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
        if (updates.getTechStack() != null) existing.setTechStack(updates.getTechStack());
        if (updates.getRole() != null) existing.setRole(updates.getRole());
        if (updates.getCompany() != null) existing.setCompany(updates.getCompany());
        if (updates.getStartDate() != null) existing.setStartDate(updates.getStartDate());
        if (updates.getEndDate() != null) existing.setEndDate(updates.getEndDate());
        if (updates.getImageUrl() != null) existing.setImageUrl(updates.getImageUrl());
        if (updates.getGithubUrl() != null) existing.setGithubUrl(updates.getGithubUrl());
        if (updates.getLiveUrl() != null) existing.setLiveUrl(updates.getLiveUrl());

        return projectRepository.save(existing);
    }
}
