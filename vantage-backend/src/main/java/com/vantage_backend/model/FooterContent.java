package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "FOOTER_SETTINGS")
@Data
public class FooterContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String copyrightText;
    private String logoAltText;
}