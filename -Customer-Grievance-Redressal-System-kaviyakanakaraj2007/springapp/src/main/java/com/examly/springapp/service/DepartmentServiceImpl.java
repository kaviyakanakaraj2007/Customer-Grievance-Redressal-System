package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // Day8_testAddDepartment
    @Override
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

   
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    
    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    
    @Override
    public Department updateDepartment(Long id, Department department) {
        return departmentRepository.findById(id).map(existing -> {
            existing.setDepartmentName(department.getDepartmentName());
            existing.setContactEmail(department.getContactEmail());
            existing.setContactPhone(department.getContactPhone());
            return departmentRepository.save(existing);
        }).orElse(null);
    }

    
    @Override
    public Page<Department> getDepartmentsPaginated(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by("departmentId").ascending());
        return departmentRepository.findAll(pageable);
    }
}