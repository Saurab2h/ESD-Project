package com.example.SalaryDistribution.Controller;

import com.example.SalaryDistribution.Entity.Staff;
import com.example.SalaryDistribution.Entity.Salary;
import com.example.SalaryDistribution.dto.BulkPayoutRequest;
import com.example.SalaryDistribution.dto.PayoutRequest;
import com.example.SalaryDistribution.service.StaffService;
import com.example.SalaryDistribution.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import javax.sql.DataSource;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins = "http://localhost:3000")
public class StaffManagementController {

    @Autowired
    private StaffService employeeService;

    @Autowired
    private SalaryService salaryService;

    // Get all employees (faculty and non-faculty)
    @GetMapping
    @PreAuthorize("hasRole('ACCOUNTS')")
    public ResponseEntity<List<com.example.SalaryDistribution.dto.StaffDTO>> getAllFaculties() {
        List<Staff> employees = employeeService.getAllStaff();
        List<com.example.SalaryDistribution.dto.StaffDTO> employeeDTOs = employees.stream()
            .map(this::convertToDTO)
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(employeeDTOs);
    }
    
    private com.example.SalaryDistribution.dto.StaffDTO convertToDTO(Staff staff) {
        com.example.SalaryDistribution.dto.StaffDTO dto = new com.example.SalaryDistribution.dto.StaffDTO();
        dto.setStaffId(staff.getStaffId());
        dto.setFirstName(staff.getFirstName());
        dto.setLastName(staff.getLastName());
        dto.setEmail(staff.getEmail());
        dto.setTitle(staff.getTitle());
        dto.setPhotographPath(staff.getPhotographPath());
        dto.setGoogleId(staff.getGoogleId());
        dto.setProfilePictureUrl(staff.getProfilePictureUrl());
        
        if (staff.getDepartment() != null) {
            com.example.SalaryDistribution.dto.DepartmentDTO deptDTO = new com.example.SalaryDistribution.dto.DepartmentDTO();
            deptDTO.setDepartmentId(staff.getDepartment().getId());
            deptDTO.setName(staff.getDepartment().getName());
            deptDTO.setCapacity(staff.getDepartment().getCapacity());
            dto.setDepartment(deptDTO);
        }
        
        return dto;
    }

    // Get all employees (not just faculty)
    @GetMapping("/all-employees")
    @PreAuthorize("hasRole('ACCOUNTS')")
    public ResponseEntity<List<Staff>> getAllStaff() {
        List<Staff> employees = employeeService.getAllStaff();
        return ResponseEntity.ok(employees);
    }

    // Get salary history for a specific faculty
    @GetMapping("/{id}/salaries")
    @PreAuthorize("hasRole('ACCOUNTS')")
    public ResponseEntity<List<Salary>> getSalaryHistory(@PathVariable Long id) {
        try {
            List<Salary> salaries = salaryService.getSalariesByEmployeeId(id);
            return ResponseEntity.ok(salaries);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Disburse salary to a single faculty
    @PostMapping("/{id}/disburse")
    // @PreAuthorize("hasRole('ACCOUNTS')")
    public ResponseEntity<Object> disburseSalary(@PathVariable Long id,
                                                  @RequestBody PayoutRequest request) {
        try {
            Salary salary = salaryService.disburseSalary(
                    id,
                    request.getAmount(),
                    request.getDescription(),
                    request.getPaymentDate()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(salary);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error disbursing salary: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    // Disburse salary to multiple faculties (bulk)
    @PostMapping("/disburse-bulk")
    @PreAuthorize("hasRole('ACCOUNTS')")
    public ResponseEntity<Object> disburseBulk(@RequestBody BulkPayoutRequest request) {
        try {
            List<Salary> salaries = salaryService.disburseBulk(
                    request.getFacultyIds(),
                    request.getAmount(),
                    request.getDescription(),
                    request.getPaymentDate()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(salaries);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error disbursing bulk salaries: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    // Debug endpoint to check current user authorities
    @Autowired
    private DataSource dataSource;

    @GetMapping("/debug")
    public ResponseEntity<Map<String, Object>> debugInfo() {
        Map<String, Object> info = new HashMap<>();
        try {
            info.put("count", employeeService.getAllStaff().size());
            info.put("user", SecurityContextHolder.getContext().getAuthentication().getName());
            info.put("authorities", SecurityContextHolder.getContext().getAuthentication().getAuthorities());
            try (java.sql.Connection conn = dataSource.getConnection()) {
                info.put("dbUrl", conn.getMetaData().getURL());
                info.put("dbUser", conn.getMetaData().getUserName());
            }
        } catch (Exception e) {
            info.put("error", e.getMessage());
        }
        return ResponseEntity.ok(info);
    }
    @GetMapping("/me")
    public ResponseEntity<Object> getCurrentUser() {
        return ResponseEntity.ok(org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication());
    }
}
