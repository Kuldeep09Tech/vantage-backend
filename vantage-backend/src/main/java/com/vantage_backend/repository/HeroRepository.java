package com.vantage_backend.repository;

import com.vantage_backend.model.HeroContent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HeroRepository extends JpaRepository<HeroContent, Long> {
    // We only need the first record since it's for the Hero section
    HeroContent findFirstByOrderByIdAsc();
}