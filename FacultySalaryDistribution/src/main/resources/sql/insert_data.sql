-- ============================================================================
-- Faculty Salary Distribution System - Data Insertion Script
-- ============================================================================
-- Description: Inserts seed data for testing and initial setup
-- Author: Database Design Team
-- Date: 2025-11-23
-- ============================================================================

-- Set character set
SET NAMES utf8mb4;

-- ============================================================================
-- Clear Existing Data (Optional - use with caution)
-- ============================================================================
-- Uncomment the following lines to clear existing data before insertion
-- SET FOREIGN_KEY_CHECKS = 0;
-- TRUNCATE TABLE salary;
-- TRUNCATE TABLE staff;
-- TRUNCATE TABLE departments;
-- SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================================
-- Insert Departments
-- ============================================================================
INSERT INTO departments (department_id, name, capacity) VALUES
(1, 'Accounts', 10),
(2, 'Computer Science and Engineering', 50),
(3, 'Electronics and Communication', 40),
(4, 'Mechanical Engineering', 45),
(5, 'Administration', 15);

-- ============================================================================
-- Insert Staff
-- ============================================================================
-- Note: Passwords are BCrypt hashed. Plain text passwords:
-- - maya.accounts@college.edu: password123
-- - vikram.prof@college.edu: faculty123
-- - neha.prof@college.edu: faculty123
-- - rohan.prof@college.edu: faculty123
-- - ishita.prof@college.edu: faculty123

INSERT INTO staff (staff_id, first_name, last_name, email, title, photograph_path, password, department_id) VALUES
-- Accounts Department Staff
(1, 'Maya', 'Deshmukh', 'maya.accounts@college.edu', 'Senior Accountant', '/photos/maya.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1),
(2, 'Arjun', 'Malhotra', 'arjun.accounts@college.edu', 'Accountant', '/photos/arjun.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1),
(11, 'Saurabh', 'Pandey', 'saurabhpandey576@gmail.com', 'Accountant', '/photos/saurabh.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1),

-- Computer Science Faculty
(3, 'Vikram', 'Joshi', 'vikram.prof@college.edu', 'Professor', '/photos/vikram.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2),
(4, 'Neha', 'Kapoor', 'neha.prof@college.edu', 'Assistant Professor', '/photos/neha.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2),
(5, 'Rohan', 'Mehta', 'rohan.prof@college.edu', 'Associate Professor', '/photos/rohan.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2),

-- Electronics Faculty
(6, 'Ishita', 'Gupta', 'ishita.prof@college.edu', 'Professor', '/photos/ishita.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3),
(7, 'Aditya', 'Sharma', 'aditya.prof@college.edu', 'Assistant Professor', '/photos/aditya.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3),

-- Mechanical Faculty
(8, 'Karan', 'Nair', 'karan.prof@college.edu', 'Professor', '/photos/karan.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 4),
(9, 'Pooja', 'Singh', 'pooja.prof@college.edu', 'Associate Professor', '/photos/pooja.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 4),

-- Administration
(10, 'Manish', 'Reddy', 'manish.admin@college.edu', 'Administrative Officer', '/photos/manish.jpg', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 5);

-- ============================================================================
-- Insert Salary Records
-- ============================================================================
-- Sample salary records for the past few months

-- Rahul Kulkarni (Professor - CSE)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(3, '2025-08-01', 75000.00, 'August 2025 Salary', 1),
(3, '2025-09-01', 75000.00, 'September 2025 Salary', 1),
(3, '2025-10-01', 75000.00, 'October 2025 Salary', 1),
(3, '2025-11-01', 75000.00, 'November 2025 Salary', 1);

-- Priya Desai (Assistant Professor - CSE)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(4, '2025-08-01', 55000.00, 'August 2025 Salary', 1),
(4, '2025-09-01', 55000.00, 'September 2025 Salary', 1),
(4, '2025-10-01', 55000.00, 'October 2025 Salary', 1),
(4, '2025-11-01', 55000.00, 'November 2025 Salary', 1);

-- Amit Patel (Associate Professor - CSE)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(5, '2025-08-01', 65000.00, 'August 2025 Salary', 1),
(5, '2025-09-01', 65000.00, 'September 2025 Salary', 1),
(5, '2025-10-01', 65000.00, 'October 2025 Salary', 1),
(5, '2025-11-01', 65000.00, 'November 2025 Salary', 1);

-- Sneha Reddy (Professor - ECE)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(6, '2025-08-01', 75000.00, 'August 2025 Salary', 1),
(6, '2025-09-01', 75000.00, 'September 2025 Salary', 1),
(6, '2025-10-01', 75000.00, 'October 2025 Salary', 1),
(6, '2025-11-01', 75000.00, 'November 2025 Salary', 1);

-- Vikram Singh (Assistant Professor - ECE)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(7, '2025-08-01', 55000.00, 'August 2025 Salary', 1),
(7, '2025-09-01', 55000.00, 'September 2025 Salary', 1),
(7, '2025-10-01', 55000.00, 'October 2025 Salary', 1),
(7, '2025-11-01', 55000.00, 'November 2025 Salary', 1);

-- Deepak Verma (Professor - Mechanical)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(8, '2025-08-01', 75000.00, 'August 2025 Salary', 1),
(8, '2025-09-01', 75000.00, 'September 2025 Salary', 1),
(8, '2025-10-01', 75000.00, 'October 2025 Salary', 1),
(8, '2025-11-01', 75000.00, 'November 2025 Salary', 1);

-- Kavita Nair (Associate Professor - Mechanical)
INSERT INTO salary (staff_id, payment_date, amount, description, status) VALUES
(9, '2025-08-01', 65000.00, 'August 2025 Salary', 1),
(9, '2025-09-01', 65000.00, 'September 2025 Salary', 1),
(9, '2025-10-01', 65000.00, 'October 2025 Salary', 1),
(9, '2025-11-01', 65000.00, 'November 2025 Salary', 1);

-- ============================================================================
-- Verification Queries
-- ============================================================================
-- Uncomment to verify data insertion

-- SELECT COUNT(*) AS department_count FROM departments;
-- SELECT COUNT(*) AS staff_count FROM staff;
-- SELECT COUNT(*) AS salary_record_count FROM salary;

-- SELECT d.name, COUNT(s.staff_id) AS staff_count 
-- FROM departments d 
-- LEFT JOIN staff s ON d.department_id = s.department_id 
-- GROUP BY d.department_id, d.name;

-- SELECT s.first_name, s.last_name, s.title, d.name AS department, COUNT(sal.id) AS salary_records
-- FROM staff s
-- LEFT JOIN departments d ON s.department_id = d.department_id
-- LEFT JOIN salary sal ON s.staff_id = sal.staff_id
-- GROUP BY s.staff_id, s.first_name, s.last_name, s.title, d.name
-- ORDER BY d.name, s.last_name;

-- ============================================================================
-- End of Script
-- ============================================================================
