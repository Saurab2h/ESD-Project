-- ============================================================================
-- Faculty Salary Distribution System - Table Creation Script
-- ============================================================================
-- Description: Creates all database tables with proper constraints, indexes,
--              and foreign key relationships following best practices
-- Author: Database Design Team
-- Date: 2025-11-23
-- ============================================================================

-- Set character set and collation
SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

-- ============================================================================
-- Table: departments
-- Description: Stores organizational departments within the institution
-- ============================================================================
CREATE TABLE IF NOT EXISTS departments (
    department_id BIGINT AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    capacity INT NOT NULL,
    
    -- Primary Key
    CONSTRAINT pk_departments PRIMARY KEY (department_id),
    
    -- Unique Constraints
    CONSTRAINT uk_department_name UNIQUE (name),
    
    -- Check Constraints
    CONSTRAINT chk_department_capacity CHECK (capacity > 0)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='Organizational departments';

-- ============================================================================
-- Table: staff
-- Description: Stores faculty and staff member information
-- ============================================================================
CREATE TABLE IF NOT EXISTS staff (
    staff_id BIGINT AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    title VARCHAR(100),
    photograph_path VARCHAR(255),
    password VARCHAR(255),
    department_id BIGINT,
    
    -- Primary Key
    CONSTRAINT pk_staff PRIMARY KEY (staff_id),
    
    -- Unique Constraints
    CONSTRAINT uk_staff_email UNIQUE (email),
    
    -- Foreign Key Constraints
    CONSTRAINT fk_staff_department 
        FOREIGN KEY (department_id) 
        REFERENCES departments(department_id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    
    -- Indexes for Performance
    INDEX idx_staff_email (email),
    INDEX idx_staff_department (department_id),
    INDEX idx_staff_name (last_name, first_name)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='Faculty and staff members';

-- ============================================================================
-- Table: salary
-- Description: Tracks salary disbursement records for staff
-- ============================================================================
CREATE TABLE IF NOT EXISTS salary (
    id BIGINT AUTO_INCREMENT,
    staff_id BIGINT NOT NULL,
    payment_date DATE NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    description VARCHAR(255),
    status INT DEFAULT 0,
    
    -- Primary Key
    CONSTRAINT pk_salary PRIMARY KEY (id),
    
    -- Foreign Key Constraints
    CONSTRAINT fk_salary_staff 
        FOREIGN KEY (staff_id) 
        REFERENCES staff(staff_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    
    -- Check Constraints
    CONSTRAINT chk_salary_amount CHECK (amount > 0),
    
    -- Indexes for Performance
    INDEX idx_salary_staff (staff_id),
    INDEX idx_salary_payment_date (payment_date),
    INDEX idx_salary_staff_date (staff_id, payment_date DESC)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='Staff salary disbursement records';

-- ============================================================================
-- End of Script
-- ============================================================================
