package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "HERO_CONTENT")
@Data
public class HeroContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String badge;
    private String headlineLine1;
    private String headlineHighlight;
    private String headlineLine2;
    private String description;
    private String buttonPrimary;
    private String buttonSecondary;
}