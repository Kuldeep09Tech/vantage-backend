package com.vantage_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "APPROACH_STEPS")
@Data
public class ApproachStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stepNumber; // Maps to the pink badge {step.id} in your React code
    private String title;
    private String description;
    private Integer stepOrder;
}