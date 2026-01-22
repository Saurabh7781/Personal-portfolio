package com.portfolio_backend.portfolio_backend.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * Simple DTO representing a work experience entry.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experience {

    private String title; // e.g., "EXPERIENCE"

    private String company;

    private String location;

    private String role;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("startDate")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("endDate")
    private LocalDate endDate; // null if present

    private List<String> highlights; // bullet points
}
