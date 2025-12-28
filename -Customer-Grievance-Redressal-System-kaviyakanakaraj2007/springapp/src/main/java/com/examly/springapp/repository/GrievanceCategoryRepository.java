package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.GrievanceCategory;
import java.util.List;

@Repository
public interface GrievanceCategoryRepository extends JpaRepository<GrievanceCategory, Long> {

    /**
     * Day 11 Requirement: 
     * This method searches for categories where the name contains the query string,
     * regardless of uppercase or lowercase letters.
     */
    List<GrievanceCategory> findByCategoryNameContainingIgnoreCase(String categoryName);
}