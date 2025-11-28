
UPDATE employees SET first_name = 'Maya', last_name = 'Deshmukh', email = 'maya.accounts@college.edu' WHERE employee_id = 1;

UPDATE employees SET first_name = 'Arjun', last_name = 'Malhotra', email = 'arjun.accounts@college.edu' WHERE employee_id = 2;

UPDATE employees SET first_name = 'Vikram', last_name = 'Joshi', email = 'vikram.prof@college.edu' WHERE employee_id = 3;

UPDATE employees SET first_name = 'Neha', last_name = 'Kapoor', email = 'neha.prof@college.edu' WHERE employee_id = 4;

UPDATE employees SET first_name = 'Rohan', last_name = 'Mehta', email = 'rohan.prof@college.edu' WHERE employee_id = 5;

UPDATE employees SET first_name = 'Ishita', last_name = 'Gupta', email = 'ishita.prof@college.edu' WHERE employee_id = 6;

UPDATE employees SET first_name = 'Aditya', last_name = 'Sharma', email = 'aditya.prof@college.edu' WHERE employee_id = 7;

UPDATE employees SET first_name = 'Karan', last_name = 'Nair', email = 'karan.prof@college.edu' WHERE employee_id = 8;

UPDATE employees SET first_name = 'Pooja', last_name = 'Singh', email = 'pooja.prof@college.edu' WHERE employee_id = 9;

UPDATE employees SET first_name = 'Manish', last_name = 'Reddy', email = 'manish.admin@college.edu' WHERE employee_id = 10;

SELECT employee_id, first_name, last_name, email, title FROM employees ORDER BY employee_id;
