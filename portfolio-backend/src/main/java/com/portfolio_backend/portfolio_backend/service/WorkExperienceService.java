package com.portfolio_backend.portfolio_backend.service;

import com.portfolio_backend.portfolio_backend.model.Experience;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WorkExperienceService {

    /**
     * Returns a single Experience entry with static content provided by the user.
     */
    public Experience getCurrentExperience() {
        return Experience.builder()
                .title("WORK EXPERIENCE")
                .company("Bosch Global Software Technologies")
                .location("Bengaluru, India")
                .role("Software Developer – Full Stack")
                // Assuming start of month for Jan 2023
                .startDate(LocalDate.of(2023, 1, 1))
                .endDate(null)
                .highlights(List.of(
                        "Developed enterprise dealer and customer management systems serving 1,000+ dealers using Java, Spring Boot, Angular, and SQL Server.",
                        "Designed and optimized RESTful APIs for warranty and product lifecycle modules, supporting 10,000+ daily transactions with 99.9% uptime.",
                        "Built reusable Angular components using TypeScript, RxJS, and Bootstrap, reducing UI development effort by 40%.",
                        "Designed and developed Spring Boot microservices following REST and layered architecture, enabling independent deployment and horizontal scaling.",
                        "Optimized SQL queries and database schemas, improving API response times and reducing execution cost by 50%.",
                        "Automated build, test, and deployment pipelines using Jenkins and Git, deploying services to Microsoft Azure with zero-downtime releases.",
                        "Improved API performance by 60% and achieved 85%+ test coverage using JUnit and Mockito."
                ))
                .build();
    }
}
