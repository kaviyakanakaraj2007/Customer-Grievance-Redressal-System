package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;

    @Override
    public GrievanceCategory addGrievanceCategory(GrievanceCategory category) {
        return grievanceCategoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllGrievanceCategories() {
        return grievanceCategoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getGrievanceCategoryById(Long id) {
        return grievanceCategoryRepository.findById(id).orElse(null);
    }

    @Override
    public GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category) {
        if (grievanceCategoryRepository.existsById(id)) {
            category.setId(id); // Ensure the ID from the URL is used
            return grievanceCategoryRepository.save(category);
        }
        return null;
    }

    @Override
    public List<GrievanceCategory> searchGrievanceCategories(String query) {
        // This is the Day 11 logic
        return grievanceCategoryRepository.findByCategoryNameContainingIgnoreCase(query);
    }
}