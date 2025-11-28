package com.example.SalaryDistribution.service;

import com.example.SalaryDistribution.Entity.Staff;
import com.example.SalaryDistribution.Entity.Salary;
import com.example.SalaryDistribution.Repository.SalaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SalaryService {

    @Autowired
    private SalaryRepository salaryRepository;

    // Get all salary records
    public List<Salary> getAllSalaries() {
        return salaryRepository.findAll();
    }

    // Get salary record by id
    public Salary getSalaryById(Integer id) {
        return salaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salary record not found with id: " + id));
    }

    // Get salaries by Staff id
    public List<Salary> getSalariesByEmployeeId(Long staffId) {
        return salaryRepository.findByStaff_StaffId(staffId);
    }

    // Create/save salary record
    public Salary saveSalary(Salary salary) {
        return salaryRepository.save(salary);
    }

    // Delete salary record
    public boolean deleteSalary(Integer id) {
        if (salaryRepository.existsById(id)) {
            salaryRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Update salary record
    public Salary updateSalary(Integer id, Salary details) {
        return salaryRepository.findById(id)
                .map(salary -> {
                    salary.setAmount(details.getAmount());
                    salary.setDescription(details.getDescription());
                    salary.setPaymentDate(details.getPaymentDate());
                    salary.setStatus(details.getStatus());
                    // salary.setEmployee(details.getEmployee()); // Usually we don't change Staff either, but user didn't ask
                    return salaryRepository.save(salary);
                })
                .orElseThrow(() -> new RuntimeException("Salary record not found with id: " + id));
    }

    // Disburse salary to a single Staff
    public Salary disburseSalary(Long staffId, BigDecimal amount, String description, LocalDate paymentDate) {
        LocalDate effectiveDate = (paymentDate != null) ? paymentDate : LocalDate.now();
        LocalDate startOfMonth = effectiveDate.withDayOfMonth(1);
        LocalDate endOfMonth = effectiveDate.withDayOfMonth(effectiveDate.lengthOfMonth());

        System.out.println("Checking for duplicate salary: Staff=" + staffId + ", Start=" + startOfMonth + ", End=" + endOfMonth);
        boolean exists = salaryRepository.existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(
                staffId, startOfMonth, endOfMonth, 1);
        System.out.println("Duplicate exists? " + exists);

        if (exists) {
            throw new RuntimeException("Salary already disbursed for this Staff for the month of " + startOfMonth.getMonth());
        }

        Salary salary = new Salary();
        Staff staff = new Staff();
        staff.setStaffId(staffId);
        salary.setStaff(staff);
        salary.setAmount(amount);
        salary.setDescription(description);
        salary.setPaymentDate(effectiveDate);
        salary.setStatus(1); // Disbursed records have status=1
        return salaryRepository.save(salary);
    }

    // Disburse salary to multiple employees (bulk)
    // Disburse salary to multiple employees (bulk)
    // Disburse salary to multiple employees (bulk)
    public List<Salary> disburseBulk(List<Long> employeeIds, BigDecimal amount, String description, LocalDate paymentDate) {
        List<Salary> salaries = new ArrayList<>();
        LocalDate effectiveDate = (paymentDate != null) ? paymentDate : LocalDate.now();
        LocalDate startOfMonth = effectiveDate.withDayOfMonth(1);
        LocalDate endOfMonth = effectiveDate.withDayOfMonth(effectiveDate.lengthOfMonth());

        for (Long staffId : employeeIds) {
            if (salaryRepository.existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(
                    staffId, startOfMonth, endOfMonth, 1)) {
                continue; // Skip if already disbursed
            }

            Salary salary = new Salary();
            Staff staff = new Staff();
            staff.setStaffId(staffId);
            salary.setStaff(staff);
            salary.setAmount(amount);
            salary.setDescription(description);
            salary.setPaymentDate(effectiveDate);
            salary.setStatus(1); // Disbursed records have status=1
            salaries.add(salaryRepository.save(salary));
        }
        return salaries;
    }
}
