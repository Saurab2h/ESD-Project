package com.example.SalaryDistribution;

import com.example.SalaryDistribution.Entity.Staff;
import com.example.SalaryDistribution.Entity.Salary;
import com.example.SalaryDistribution.Repository.SalaryRepository;
import com.example.SalaryDistribution.service.SalaryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

class SalaryDisbursementTest {

    @Mock
    private SalaryRepository salaryRepository;

    @InjectMocks
    private SalaryService employeeSalaryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDisburseSalary_Success() {
        Long staffId = 1L;
        BigDecimal amount = new BigDecimal("5000");
        String description = "October Salary";
        LocalDate paymentDate = LocalDate.of(2023, 10, 15);

        when(salaryRepository.existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(
                anyLong(), any(LocalDate.class), any(LocalDate.class), eq(1)))
                .thenReturn(false);

        when(salaryRepository.save(any(Salary.class))).thenAnswer(invocation -> {
            Salary salary = invocation.getArgument(0);
            salary.setId(1);
            return salary;
        });

        Salary result = employeeSalaryService.disburseSalary(staffId, amount, description, paymentDate);

        assertNotNull(result);
        assertEquals(paymentDate, result.getPaymentDate());
        assertEquals(amount, result.getAmount());
    }

    @Test
    void testDisburseSalary_Duplicate() {
        Long staffId = 1L;
        BigDecimal amount = new BigDecimal("5000");
        String description = "October Salary";
        LocalDate paymentDate = LocalDate.of(2023, 10, 15);

        when(salaryRepository.existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(
                eq(staffId), any(LocalDate.class), any(LocalDate.class), eq(1)))
                .thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            employeeSalaryService.disburseSalary(staffId, amount, description, paymentDate);
        });
    }

    @Test
    void testDisburseSalary_ConsecutiveMonths() {
        Long staffId = 1L;
        BigDecimal amount = new BigDecimal("5000");
        
        // October
        LocalDate date1 = LocalDate.of(2023, 10, 15);
        when(salaryRepository.existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(
                eq(staffId), 
                eq(LocalDate.of(2023, 10, 1)), 
                eq(LocalDate.of(2023, 10, 31)), 
                eq(1)))
                .thenReturn(false);

        // November
        LocalDate date2 = LocalDate.of(2023, 11, 15);
        when(salaryRepository.existsByStaff_StaffIdAndPaymentDateBetweenAndStatus(
                eq(staffId), 
                eq(LocalDate.of(2023, 11, 1)), 
                eq(LocalDate.of(2023, 11, 30)), 
                eq(1)))
                .thenReturn(false);
        
        when(salaryRepository.save(any(Salary.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> employeeSalaryService.disburseSalary(staffId, amount, "Oct", date1));
        assertDoesNotThrow(() -> employeeSalaryService.disburseSalary(staffId, amount, "Nov", date2));
    }
}
