package com.vantage_backend.repository;

import com.vantage_backend.model.Founder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FounderRepository extends JpaRepository<Founder, Long> {
}