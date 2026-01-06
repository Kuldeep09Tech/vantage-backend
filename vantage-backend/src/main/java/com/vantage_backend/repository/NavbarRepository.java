package com.vantage_backend.repository;

import com.vantage_backend.model.NavbarLink;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NavbarRepository extends JpaRepository<NavbarLink, Long> {
    // Fetches all links sorted by the order column
    List<NavbarLink> findAllByOrderByItemOrderAsc();
}