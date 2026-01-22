package com.portfolio_backend.portfolio_backend.controller;

import com.portfolio_backend.portfolio_backend.entity.Project;
import com.portfolio_backend.portfolio_backend.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ProjectController.class)
@Import(ProjectControllerTest.TestConfig.class)
class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Configuration
    static class TestConfig {
        @Bean
        public ProjectService projectService() {
            return new ProjectService(null) {
                @Override
                public List<Project> saveProjects(List<Project> projects) {
                    return projects; // echo back for test purposes
                }

                @Override
                public void deleteAllProjects() {
                    // no-op for test
                }

                @Override
                public void deleteProjectById(Long id) {
                    // no-op for test
                }

                @Override
                public Project updateProject(Long id, Project updates) {
                    updates.setId(id);
                    return updates;
                }
            };
        }
    }

    @Test
    void bulkCreateEndpointShouldReturnCreated() throws Exception {
        String body = "[{'title':'Ekart','description':'online ecommerce shopping portal','techStack':'HTML,CSS,TypeScript'}," +
                "{'title':'springPractice','description':'Spring application for understanding more about springboot framework'}," +
                "{'title':'SpringBootCrud','description':'CRUD Operations in SpringBoot'}]".replace('\'','\"');

        mockMvc.perform(post("/api/projects/bulk")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated());
    }

    @Test
    void deleteAllEndpointShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/projects"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteByIdEndpointShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/projects/42"))
                .andExpect(status().isNoContent());
    }

    @Test
    void updateEndpointShouldReturnOk() throws Exception {
        String body = "{'description':'Online ecommerce shopping portal','techStack':'HTML,CSS,TypeScript'}".replace('\'','\"');

        mockMvc.perform(put("/api/projects/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk());
    }
}
