package com.vantage_backend.repository;

import com.vantage_backend.model.WhyButterItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WhyButterRepository extends JpaRepository<WhyButterItem, Long> {
}