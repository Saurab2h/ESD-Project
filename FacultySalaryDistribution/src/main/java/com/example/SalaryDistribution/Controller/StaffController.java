package com.example.SalaryDistribution.Controller;

import com.example.SalaryDistribution.Entity.Staff;
import com.example.SalaryDistribution.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/faculties")
public class StaffController {

    @Autowired
    private StaffService service;

    // Get all employees
    @GetMapping
    public List<Staff> getAllStaff() {
        return service.getAllStaff();
    }

    // Get Staff by id
    @GetMapping("/{id}")
    public ResponseEntity<Staff> getStaffById(@PathVariable Long id) {
        Staff staff = service.getStaffById(id);
        if (staff != null) {
            return ResponseEntity.ok(staff);
        }
        return ResponseEntity.notFound().build();
    }

    // Get Staff by email
    @GetMapping("/byEmail/{email}")
    public ResponseEntity<Staff> getStaffByEmail(@PathVariable String email) {
        Staff staff = service.getStaffByEmail(email);
        if (staff != null) {
            return ResponseEntity.ok(staff);
        }
        return ResponseEntity.notFound().build();
    }

    // Create a new Staff
    @PostMapping
    public ResponseEntity<Object> createEmployee(@RequestBody Staff staff) {
        try {
            Staff saved = service.saveEmployee(staff);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException ex) {
            // Custom message for email duplicate
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ex.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error: " + e.getMessage());
        }
    }

    // Update an existing Staff
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateEmployee(@PathVariable Long id,
                                                   @RequestBody Staff staff) {
        try {
            Staff updated = service.updateEmployee(id, staff);
            if (updated != null) {
                return ResponseEntity.ok("Staff updated successfully");
            }
            return ResponseEntity.notFound().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating Staff");
        }
    }

    // Delete an Staff
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        try {
            boolean deleted = service.deleteEmployee(id);
            if (deleted) {
                return ResponseEntity.ok("Staff deleted successfully");
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Staff not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting Staff");
        }
    }
}
