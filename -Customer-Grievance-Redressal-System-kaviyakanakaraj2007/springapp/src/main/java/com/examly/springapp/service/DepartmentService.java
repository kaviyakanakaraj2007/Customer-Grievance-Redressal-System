package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Department;
import org.springframework.data.domain.Page;  // Add this import

public interface DepartmentService {

    Department addDepartment(Department department);

    List<Department> getAllDepartments();

    Department getDepartmentById(Long id);

    Department updateDepartment(Long id, Department department);

    // Pagination method for Day9 tests
    Page<Department> getDepartmentsPaginated(int pageNo, int pageSize);
}