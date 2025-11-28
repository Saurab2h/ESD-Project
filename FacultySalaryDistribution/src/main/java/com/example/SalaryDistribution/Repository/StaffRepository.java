package com.example.SalaryDistribution.Repository;

import com.example.SalaryDistribution.Entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    Optional<Staff> findByEmail(String email);
    Optional<Staff> findByGoogleId(String googleId);
    List<Staff> findByTitleContaining(String title);
    
    @Query(value = "SELECT d.name FROM department d INNER JOIN staff s ON s.department_id = d.department_id WHERE s.staff_id = :staffId", nativeQuery = true)
    String findDepartmentNameByStaffId(@Param("staffId") Long staffId);
}
