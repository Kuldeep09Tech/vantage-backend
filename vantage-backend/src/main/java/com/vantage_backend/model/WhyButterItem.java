package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "WHY_BUTTER")
@Data
public class WhyButterItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Lob
    private String description;

    @Column(name = "IMAGE_URL")
    private String image;
}