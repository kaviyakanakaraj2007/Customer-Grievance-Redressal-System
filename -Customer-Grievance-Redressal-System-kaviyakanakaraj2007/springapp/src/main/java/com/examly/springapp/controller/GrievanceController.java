package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    // Day 12: Must return 201 Created for test compatibility
    @PostMapping
    public ResponseEntity<Grievance> createGrievance(@RequestBody Grievance grievance) {
        Grievance savedGrievance = grievanceService.addGrievance(grievance);
        return new ResponseEntity<>(savedGrievance, HttpStatus.CREATED);
    }

    // Day 6: Must return 204 No Content if the database is empty
    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> grievances = grievanceService.getAllGrievances();
        if (grievances.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(grievances, HttpStatus.OK);
    }

    // Day 6: Must return "Grievance not found" string and 404 status
    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable("id") Long id) {
        Grievance grievance = grievanceService.getGrievanceById(id);
        if (grievance != null) {
            return new ResponseEntity<>(grievance, HttpStatus.OK);
        }
        return new ResponseEntity<>("Grievance not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable("id") Long id, @RequestBody Grievance grievance) {
        Grievance updated = grievanceService.updateGrievance(id, grievance);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable("id") Long id) {
        boolean deleted = grievanceService.deleteGrievance(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
    }
}