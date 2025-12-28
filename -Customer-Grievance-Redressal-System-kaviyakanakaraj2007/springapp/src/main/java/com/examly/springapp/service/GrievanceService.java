package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface GrievanceService {
    Grievance addGrievance(Grievance grievance);
    List<Grievance> getAllGrievances();
    Grievance getGrievanceById(Long id);
    Grievance updateGrievance(Long id, Grievance grievance);
    Page<Grievance> getGrievancesWithPagination(Pageable pageable);
    
    // Crucial for the delete endpoint to function
    boolean deleteGrievance(Long id);
}