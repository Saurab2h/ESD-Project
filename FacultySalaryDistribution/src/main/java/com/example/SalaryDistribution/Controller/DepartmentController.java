package com.example.SalaryDistribution.Controller;

import com.example.SalaryDistribution.Entity.Department;
import com.example.SalaryDistribution.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    // Get all departments
    @GetMapping
    public List<Department> getAllDepartments() {
        return service.getAllDepartments();
    }

    // Get department by id
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        try {
            Department department = service.getDepartmentById(id);
            return ResponseEntity.ok(department);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Create a new department
    @PostMapping
    public ResponseEntity<Department> createDepartment(@RequestBody Department department) {
        try {
            Department saved = service.saveDepartment(department);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Update an existing department
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateDepartment(@PathVariable Long id,
                                                       @RequestBody Department department) {
        try {
            Department updated = service.updateDepartment(id, department);
            if (updated != null) {
                return ResponseEntity.ok("Department updated successfully");
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating department");
        }
    }

    // Delete a department
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
        try {
            boolean deleted = service.deleteDepartment(id);
            if (deleted) {
                return ResponseEntity.ok("Department deleted successfully");
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Department not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting department");
        }
    }
}
