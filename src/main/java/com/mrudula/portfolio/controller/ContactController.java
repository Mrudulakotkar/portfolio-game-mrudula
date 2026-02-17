package com.mrudula.portfolio.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for Contact endpoints.
 * Handles contact form submissions and inquiries.
 */
@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final JavaMailSender mailSender;

    @Value("${contact.recipient-email:mrudulakotkar@gmail.com}")
    private String recipientEmail;

    public ContactController(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    /**
     * Get contact information
     * GET /api/contact
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getContact() {
        Map<String, Object> contactInfo = new HashMap<>();
        contactInfo.put("email", recipientEmail);
        contactInfo.put("phone", "+91-XXXXXXXXXX");
        contactInfo.put("linkedin", "https://linkedin.com/in/mrudula-kotkar");
        contactInfo.put("github", "https://github.com/Mrudulakotkar");
        contactInfo.put("location", "Pune, India");

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", contactInfo);
        response.put("message", "Contact information retrieved");
        return ResponseEntity.ok(response);
    }

    /**
     * Submit a contact form
     * POST /api/contact
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> submitContact(@RequestBody Map<String, String> contactForm) {
        // Validate required fields
        if (!contactForm.containsKey("name") || !contactForm.containsKey("email") || !contactForm.containsKey("message")) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "VALIDATION_ERROR");
            errorResponse.put("message", "Name, email, and message are required");
            errorResponse.put("statusCode", 400);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

        String name = contactForm.get("name");
        String email = contactForm.get("email");
        String subject = contactForm.getOrDefault("subject", "Portfolio contact form message");
        String message = contactForm.get("message");

        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(recipientEmail);
            mail.setReplyTo(email);
            mail.setSubject("[Portfolio] " + subject);
            mail.setText(
                    "New contact form submission\n\n" +
                    "Name: " + name + "\n" +
                    "Email: " + email + "\n" +
                    "Submitted At: " + LocalDateTime.now() + "\n\n" +
                    "Message:\n" + message
            );

            mailSender.send(mail);
        } catch (Exception ex) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "EMAIL_SEND_FAILED");
            errorResponse.put("message", "Unable to send email right now. Check mail configuration.");
            errorResponse.put("statusCode", 500);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }

        Map<String, Object> submissionData = new HashMap<>();
        submissionData.put("id", System.currentTimeMillis()); // Temporary ID
        submissionData.put("name", name);
        submissionData.put("email", email);
        submissionData.put("message", message);
        submissionData.put("submittedAt", LocalDateTime.now());

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", submissionData);
        response.put("message", "Thank you! Your message has been sent.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}