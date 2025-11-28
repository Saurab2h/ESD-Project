-- ============================================================================
-- Faculty Salary Distribution System - Schema Alteration Script
-- ============================================================================
-- Description: Contains ALTER statements for schema modifications and updates
-- Author: Database Design Team
-- Date: 2025-11-23
-- ============================================================================

-- This file contains ALTER statements for future schema modifications
-- Currently no alterations needed as this is the initial schema

-- ============================================================================
-- EXAMPLE ALTER STATEMENTS (for future reference)
-- ============================================================================

-- ----------------------------------------------------------------------------
-- Adding New Columns
-- ----------------------------------------------------------------------------

-- Add phone number to employees table
-- ALTER TABLE employees 
-- ADD COLUMN phone_number VARCHAR(20) AFTER email;

-- Add created_at timestamp to track record creation
-- ALTER TABLE employees 
-- ADD COLUMN created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Add updated_at timestamp to track record updates
-- ALTER TABLE employees 
-- ADD COLUMN updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP;

-- ----------------------------------------------------------------------------
-- Modifying Existing Columns
-- ----------------------------------------------------------------------------

-- Increase title column length
-- ALTER TABLE employees 
-- MODIFY COLUMN title VARCHAR(150);

-- Change amount precision in salary table
-- ALTER TABLE employee_salary 
-- MODIFY COLUMN amount DECIMAL(12, 2) NOT NULL;

-- ----------------------------------------------------------------------------
-- Adding Indexes
-- ----------------------------------------------------------------------------

-- Add index on employee title for faster filtering
-- ALTER TABLE employees 
-- ADD INDEX idx_employee_title (title);

-- Add composite index for salary queries
-- ALTER TABLE employee_salary 
-- ADD INDEX idx_salary_date_amount (payment_date, amount);

-- ----------------------------------------------------------------------------
-- Adding Constraints
-- ----------------------------------------------------------------------------

-- Add check constraint for positive salary amount
-- ALTER TABLE employee_salary 
-- ADD CONSTRAINT chk_positive_amount CHECK (amount > 0);

-- Add check constraint for valid email format
-- ALTER TABLE employees 
-- ADD CONSTRAINT chk_email_format CHECK (email REGEXP '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$');

-- ----------------------------------------------------------------------------
-- Dropping Constraints
-- ----------------------------------------------------------------------------

-- Drop a constraint
-- ALTER TABLE employees 
-- DROP CONSTRAINT chk_email_format;

-- Drop an index
-- ALTER TABLE employees 
-- DROP INDEX idx_employee_title;

-- ----------------------------------------------------------------------------
-- Renaming Columns
-- ----------------------------------------------------------------------------

-- Rename a column
-- ALTER TABLE employees 
-- CHANGE COLUMN photograph_path photo_url VARCHAR(255);

-- ----------------------------------------------------------------------------
-- Adding Foreign Keys
-- ----------------------------------------------------------------------------

-- Add foreign key constraint (if not added during table creation)
-- ALTER TABLE employees 
-- ADD CONSTRAINT fk_employee_department 
--     FOREIGN KEY (department_id) 
--     REFERENCES departments(department_id)
--     ON DELETE SET NULL
--     ON UPDATE CASCADE;

-- ============================================================================
-- End of Script
-- ============================================================================
