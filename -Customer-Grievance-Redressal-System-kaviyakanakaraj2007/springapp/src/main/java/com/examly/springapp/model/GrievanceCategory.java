package com.examly.springapp.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
public class GrievanceCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Use 'id' for Day 10/11 compatibility

    private String categoryName;
    private String description;

    // ManyToOne must be optional so Day 10 tests don't fail when department is missing
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id", nullable = true)
    private Department department;

    public GrievanceCategory() {}
 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    // Add categoryId getter/setter for test compatibility
    @JsonProperty("categoryId")
    public Long getCategoryId() { return id; }
    
    @JsonProperty("categoryId")
    public void setCategoryId(Long categoryId) { this.id = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}