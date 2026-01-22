package com.portfolio_backend.portfolio_backend.controller;

import com.portfolio_backend.portfolio_backend.model.Experience;
import com.portfolio_backend.portfolio_backend.service.WorkExperienceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/experience")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class WorkExperienceController {

    private final WorkExperienceService workExperienceService;

    @GetMapping
    public Experience getExperience() {
        return workExperienceService.getCurrentExperience();
    }
}
