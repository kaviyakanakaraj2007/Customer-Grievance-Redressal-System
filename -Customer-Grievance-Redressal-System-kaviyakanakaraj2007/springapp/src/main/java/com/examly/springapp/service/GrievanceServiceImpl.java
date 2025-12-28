package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.GrievanceRepository;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;
    
    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public Grievance addGrievance(Grievance grievance) {
        // Ensure related entities exist before saving
        if (grievance.getGrievanceCategory() != null && grievance.getGrievanceCategory().getId() != null) {
            GrievanceCategory category = grievanceCategoryRepository.findById(grievance.getGrievanceCategory().getId()).orElse(null);
            grievance.setGrievanceCategory(category);
        }
        
        if (grievance.getComplainant() != null && grievance.getComplainant().getUserId() != null) {
            User user = userRepository.findById(grievance.getComplainant().getUserId()).orElse(null);
            grievance.setComplainant(user);
        }
        
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(Long id) {
        return grievanceRepository.findById(id).orElse(null);
    }

    @Override
    public Grievance updateGrievance(Long id, Grievance grievance) {
        if (grievanceRepository.existsById(id)) {
            grievance.setGrievanceId(id); 
            return grievanceRepository.save(grievance);
        }
        return null;
    }

    @Override
    public Page<Grievance> getGrievancesWithPagination(Pageable pageable) {
        return grievanceRepository.findAll(pageable);
    }

    @Override
    public boolean deleteGrievance(Long id) {
        if (grievanceRepository.existsById(id)) {
            grievanceRepository.deleteById(id);
            return true;
        }
        return false;
    }
}