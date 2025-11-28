package com.example.SalaryDistribution.Repository;

import com.example.SalaryDistribution.Entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalaryRepository extends JpaRepository<Salary, Integer> {
    List<Salary> findByStaff_StaffId(Long staffId);

    boolean existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(Long staffId, java.time.LocalDate startDate, java.time.LocalDate endDate, Integer status);
}
