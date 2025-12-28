package com.examly.springapp.controller;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService categoryService;

    // Day 10 Add
    @PostMapping
    public ResponseEntity<GrievanceCategory> addGrievanceCategory(@RequestBody GrievanceCategory category) {
        return new ResponseEntity<>(categoryService.addGrievanceCategory(category), HttpStatus.CREATED);
    }

    // Day 10 Get All
    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllGrievanceCategories() {
        return ResponseEntity.ok(categoryService.getAllGrievanceCategories());
    }

    // Day 10 Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getGrievanceCategoryById(@PathVariable("id") Long id) {
        GrievanceCategory cat = categoryService.getGrievanceCategoryById(id);
        return (cat != null) ? ResponseEntity.ok(cat) : ResponseEntity.notFound().build();
    }

    // Day 10 Update
    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategory(@PathVariable("id") Long id, @RequestBody GrievanceCategory category) {
        GrievanceCategory updated = categoryService.updateGrievanceCategory(id, category);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // Day 11 SEARCH (Added without removing Day 10)
    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategories(@PathVariable("query") String query) {
        return ResponseEntity.ok(categoryService.searchGrievanceCategories(query));
    }
}