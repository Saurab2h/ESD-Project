-- ============================================================================
-- Faculty Salary Distribution System - Delete All Data Script
-- ============================================================================
-- Description: Deletes all data from tables while respecting foreign key
--              constraints. Tables are truncated in the correct order.
-- Author: Database Design Team
-- Date: 2025-11-23
-- ============================================================================

-- Disable foreign key checks temporarily
SET FOREIGN_KEY_CHECKS = 0;

-- Delete data from all tables
TRUNCATE TABLE employee_salary;
TRUNCATE TABLE employees;
TRUNCATE TABLE departments;

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;

-- Verify deletion
SELECT 'employee_salary' AS table_name, COUNT(*) AS record_count FROM employee_salary
UNION ALL
SELECT 'employees' AS table_name, COUNT(*) AS record_count FROM employees
UNION ALL
SELECT 'departments' AS table_name, COUNT(*) AS record_count FROM departments;

-- ============================================================================
-- End of Script
-- ============================================================================
