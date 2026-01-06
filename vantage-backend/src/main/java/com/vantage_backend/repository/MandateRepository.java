package com.vantage_backend.repository;

import com.vantage_backend.model.Mandate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MandateRepository extends JpaRepository<Mandate, Long> {
}