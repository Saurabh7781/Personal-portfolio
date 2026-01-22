package com.portfolio_backend.portfolio_backend.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @JsonProperty("techStack")
    @Column(name = "tech_stack", length = 255)
    private String techStack;

    @Column(name = "role", length = 100)
    private String role;

    @Column(name = "company", length = 100)
    private String company;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "start_date")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "end_date")
    private LocalDate endDate;

    @JsonProperty("imageUrl")
    @Column(name = "image_url", length = 255)
    private String imageUrl;

    @JsonProperty("githubUrl")
    @Column(name = "github_url", length = 255)
    private String githubUrl;

    @JsonProperty("liveUrl")
    @Column(name = "live_url", length = 255)
    private String liveUrl;

    @Column(name = "created_at", updatable = false, insertable = false)
    private LocalDateTime createdAt;
}
