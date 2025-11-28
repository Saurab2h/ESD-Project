package com.example.SalaryDistribution.service;

import com.example.SalaryDistribution.Entity.Staff;
import com.example.SalaryDistribution.Entity.Department;
import com.example.SalaryDistribution.Repository.StaffRepository;
import com.example.SalaryDistribution.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // Get Staff by id
    public Staff getStaffById(Long id) {
        return staffRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Staff not found with id: " + id));
    }

    // Get all employees
    public List<Staff> getAllStaff() {
        List<Staff> employees = staffRepository.findAll();
        employees.forEach(emp -> {
            System.out.println("Staff: " + emp.getFirstName() + ", Dept: " + emp.getDepartment());
        });
        return employees;
    }

    // Get Staff by email
    public Staff getStaffByEmail(String email) {
        return staffRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Staff not found with email: " + email));
    }

    // Create / save Staff
    public Staff saveEmployee(Staff staff) {
    try {
        //  1. Load Department by ID (fix for null name/capacity)
        if (staff.getDepartment() != null && staff.getDepartment().getId() != null) {
            Long deptId = staff.getDepartment().getId();

            Department dept = departmentRepository.findById(deptId)
                    .orElseThrow(() -> new RuntimeException("Invalid department ID: " + deptId));

            staff.setDepartment(dept); // attach full department object
        } else {
            throw new RuntimeException("Department ID is required");
        }

        // 2. Check duplicate email BEFORE saving
        staffRepository.findByEmail(staff.getEmail()).ifPresent(e -> {
            throw new RuntimeException("Email '" + staff.getEmail() + "' is already registered");
        });

        // 3. Save finally
        return staffRepository.save(staff);

    } catch (org.springframework.dao.DataIntegrityViolationException e) {

        String message = e.getMostSpecificCause().getMessage();

        // Duplicate email (MySQL error)
        if (message.contains("Duplicate entry") && message.contains("email")) {
            throw new RuntimeException("Email '" + staff.getEmail() + "' is already registered");
        }

        // Foreign key violation
        if (message.contains("foreign key")) {
            throw new RuntimeException("Invalid department reference");
        }

        throw new RuntimeException("Database constraint violation: " + message);

    } catch (Exception e) {
        e.printStackTrace();
        throw new RuntimeException("Failed to save Staff: " + e.getMessage());
    }
}


    // Delete Staff
    public boolean deleteEmployee(Long id) {
        if (staffRepository.existsById(id)) {
            staffRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Update Staff
    public Staff updateEmployee(Long id, Staff details) {

    Staff emp = staffRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Staff not found with id: " + id));

    emp.setFirstName(details.getFirstName());
    emp.setLastName(details.getLastName());
    emp.setTitle(details.getTitle());
    emp.setPhotographPath(details.getPhotographPath());
    emp.setPassword(details.getPassword());

    if (details.getDepartment() != null) {
        Long deptId = details.getDepartment().getId();
        Department dept = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Invalid department ID: " + deptId));
        emp.setDepartment(dept);
    }

    try {
        return staffRepository.save(emp);
    } catch (DataIntegrityViolationException e) {
        throw new RuntimeException(e.getMostSpecificCause().getMessage());
    }
}

    // Get all faculty members
    public List<Staff> getAllFaculty() {
        return staffRepository.findByTitleContaining("Professor");
    }
}
