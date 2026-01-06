package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "FOUNDERS")
@Data
public class Founder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String title;
    private String description;

    @Column(name = "IMAGE_URL")
    private String image; //

    @Column(name = "LINKEDIN_URL")
    private String linkedin; //
}