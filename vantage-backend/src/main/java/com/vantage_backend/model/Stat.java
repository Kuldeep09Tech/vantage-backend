package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "SITE_STATS")
@Data
public class Stat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "STAT_VALUE")
    private String value;
    @Column(name = "STAT_TEXT")
    private String text;
}