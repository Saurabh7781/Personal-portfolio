package com.portfolio_backend.portfolio_backend.controller;

import com.portfolio_backend.portfolio_backend.service.WorkExperienceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = WorkExperienceController.class)
@Import(WorkExperienceService.class)
class WorkExperienceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnExperienceEndpoint() throws Exception {
        mockMvc.perform(get("/api/experience"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("EXPERIENCE")));
    }
}
