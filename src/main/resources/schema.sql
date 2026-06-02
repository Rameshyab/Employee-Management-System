-- Create the database (run this first if it doesn't exist)
CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

-- Employee table
CREATE TABLE IF NOT EXISTS employees (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_name VARCHAR(100)   NOT NULL,
    email         VARCHAR(150)   NOT NULL UNIQUE,
    department    VARCHAR(100)   NOT NULL,
    salary        DECIMAL(10, 2) NOT NULL,
    joining_date  DATE           NOT NULL,
    created_at    TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Sample data to test with
INSERT INTO employees (employee_name, email, department, salary, joining_date) VALUES
('Rahul Sharma',   'rahul.sharma@example.com',   'Engineering',  75000.00, '2022-01-15'),
('Priya Mehta',    'priya.mehta@example.com',    'HR',           55000.00, '2021-06-10'),
('Arjun Verma',    'arjun.verma@example.com',    'Engineering',  80000.00, '2020-03-22'),
('Sneha Patel',    'sneha.patel@example.com',    'Finance',      65000.00, '2023-07-01'),
('Karan Nair',     'karan.nair@example.com',     'Marketing',    60000.00, '2022-11-20');
