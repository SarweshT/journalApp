package com.example.journal.service;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
@Slf4j
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @Test
    public void testEmail() {

        assertDoesNotThrow(() ->
                emailService.sendEmail(
                        "tekalesarvesh654@gmail.com",
                        "Spring Boot Email Test",
                        "This is a test email from Journal Application"
                )
        );

        log.info("Job done!");
    }
}
