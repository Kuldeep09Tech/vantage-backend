package com.vantage_backend.repository;

import com.vantage_backend.model.ApproachStep;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApproachRepository extends JpaRepository<ApproachStep, Long> {
    // Crucial: Fetch them in the correct sequence
    List<ApproachStep> findAllByOrderByStepOrderAsc();
}