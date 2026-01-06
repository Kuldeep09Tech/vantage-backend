package com.vantage_backend.repository;

import com.vantage_backend.model.FooterContent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FooterRepository extends JpaRepository<FooterContent, Long> {
    FooterContent findFirstByOrderByIdAsc();
}