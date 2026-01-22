package com.portfolio_backend.portfolio_backend.controller;

import com.portfolio_backend.portfolio_backend.model.Contact;
import com.portfolio_backend.portfolio_backend.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ContactController {

    private final ContactService contactService;

    @GetMapping
    public Contact getContact() {
        return contactService.getContact();
    }
}
