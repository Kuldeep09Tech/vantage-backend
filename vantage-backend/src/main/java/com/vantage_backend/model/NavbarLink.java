package com.vantage_backend.model;
import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "NAVBAR_LINKS")
public class NavbarLink {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String label;
    private String url;
    private Integer itemOrder;
    private boolean isButton;
}
