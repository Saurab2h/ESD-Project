package com.example.SalaryDistribution.service;

import com.example.SalaryDistribution.Entity.Department;
import com.example.SalaryDistribution.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // Get all departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get department by id
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    // Create/save department
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Delete department
    public boolean deleteDepartment(Long id) {
        if (departmentRepository.existsById(id)) {
            departmentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Update department
    public Department updateDepartment(Long id, Department details) {
        return departmentRepository.findById(id)
                .map(dept -> {
                    dept.setName(details.getName());
                    dept.setCapacity(details.getCapacity());
                    return departmentRepository.save(dept);
                })
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }
}
