package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "CONTACT_MESSAGES")
@Data
public class ContactMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String workEmail;
    private String phone;
    private String companyName;

    @Lob
    private String message;

    private LocalDateTime submittedAt = LocalDateTime.now();
}