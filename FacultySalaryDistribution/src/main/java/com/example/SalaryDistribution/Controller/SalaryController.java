package com.example.SalaryDistribution.Controller;

import com.example.SalaryDistribution.Entity.Salary;
import com.example.SalaryDistribution.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
public class SalaryController {

    @Autowired
    private SalaryService service;

    // Get all salary records
    @GetMapping
    public List<Salary> getAllSalaries() {
        return service.getAllSalaries();
    }

    // Get salary record by id
    @GetMapping("/{id}")
    public ResponseEntity<Salary> getSalaryById(@PathVariable Integer id) {
        try {
            Salary salary = service.getSalaryById(id);
            return ResponseEntity.ok(salary);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Get salary records by Staff id
    @GetMapping("/Staff/{staffId}")
    public List<Salary> getSalariesByEmployeeId(@PathVariable Long staffId) {
        return service.getSalariesByEmployeeId(staffId);
    }

    // Create a new salary record
    @PostMapping
    public ResponseEntity<Salary> createSalary(@RequestBody Salary salary) {
        try {
            Salary saved = service.saveSalary(salary);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Update an existing salary record
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateSalary(@PathVariable Integer id,
                                                       @RequestBody Salary salary) {
        try {
            Salary updated = service.updateSalary(id, salary);
            if (updated != null) {
                return ResponseEntity.ok("Salary record updated successfully");
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating salary record");
        }
    }

    // Delete a salary record
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSalary(@PathVariable Integer id) {
        try {
            boolean deleted = service.deleteSalary(id);
            if (deleted) {
                return ResponseEntity.ok("Salary record deleted successfully");
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Salary record not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting salary record");
        }
    }
}
