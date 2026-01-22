package com.portfolio_backend.portfolio_backend.controller;

import com.portfolio_backend.portfolio_backend.service.ContactService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ContactController.class)
@Import(ContactService.class)
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnContact() throws Exception {
        mockMvc.perform(get("/api/contact"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("9518714994")))
                .andExpect(content().string(containsString("saurabhss7781@gmail.com")))
                .andExpect(content().string(containsString("linkedin.com")))
                .andExpect(content().string(containsString("github.com")));
    }
}
