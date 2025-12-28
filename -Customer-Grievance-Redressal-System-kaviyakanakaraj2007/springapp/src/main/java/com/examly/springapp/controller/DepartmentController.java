package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // Day8_testAddDepartment
    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        Department saved = departmentService.addDepartment(department);
        return new ResponseEntity<>(saved, HttpStatus.CREATED); // ✅ 201
    }

    // Day8_testGetAllDepartments
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments()); // ✅ 200
    }

    // Day8_testGetDepartmentById
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        Department dept = departmentService.getDepartmentById(id);
        if (dept != null) {
            return ResponseEntity.ok(dept); // ✅ 200
        }
        return ResponseEntity.notFound().build(); // ✅ 404 if not found
    }

    // Day8_testUpdateDepartment
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable Long id,
            @RequestBody Department department) {

        Department updated = departmentService.updateDepartment(id, department);
        if (updated != null) {
            return ResponseEntity.ok(updated); // ✅ 200
        }
        return ResponseEntity.notFound().build(); // ✅ 404 if not found
    }

    // Day9_testPagination
    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<Department>> getDepartmentsPaginated(
            @PathVariable int pageNo,
            @PathVariable int pageSize) {

        Page<Department> page = departmentService.getDepartmentsPaginated(pageNo, pageSize);
        return new ResponseEntity<>(page, HttpStatus.OK); // ✅ 200
    }
}