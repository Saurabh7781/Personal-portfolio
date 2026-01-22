package com.portfolio_backend.portfolio_backend.service;

import com.portfolio_backend.portfolio_backend.model.Contact;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    /**
     * Returns static contact details. Assumes email is the corrected form of the provided value.
     */
    public Contact getContact() {
        return Contact.builder()
                .phone("9518714994")
                // The provided email had a missing dot; assuming intended: gmail.com
                .email("saurabhss7781@gmail.com")
                .linkedinUrl("https://www.linkedin.com/in/saurabh-sathe-86b0b4220/")
                .githubUrl("https://github.com/Saurabh7781")
                .build();
    }
}
