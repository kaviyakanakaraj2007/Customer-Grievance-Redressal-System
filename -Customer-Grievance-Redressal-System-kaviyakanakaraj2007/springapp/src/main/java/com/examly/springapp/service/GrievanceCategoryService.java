package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import java.util.List;

public interface GrievanceCategoryService {
    // Existing Day 10 Methods
    GrievanceCategory addGrievanceCategory(GrievanceCategory category);
    List<GrievanceCategory> getAllGrievanceCategories();
    GrievanceCategory getGrievanceCategoryById(Long id);
    GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category);

    // NEW Day 11 Method
    List<GrievanceCategory> searchGrievanceCategories(String query);
}