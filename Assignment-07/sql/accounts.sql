
-- ==========================================
-- ASSIGNMENT 05: BANKING APPLICATION
-- Focus: SQL - Retrieve, Filter and Sort
-- ==========================================

-- 1. Create database
CREATE DATABASE IF NOT EXISTS banking_assignment05;

-- 2. Select database
USE banking_assignment05;

-- 3. Create accounts table
CREATE TABLE IF NOT EXISTS accounts (
                                        account_number INT PRIMARY KEY,
                                        account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL
    );

-- 4. Insert sample account records
INSERT INTO accounts
(account_number, account_holder, balance)
VALUES
    (101, 'Rakesh', 1000.00),
    (102, 'Rahul', 2500.00),
    (103, 'Amit', 500.00),
    (104, 'Priya', 5000.00),
    (105, 'Sneha', 1500.00);

-- 5. Retrieve all account records
SELECT * FROM accounts;

-- 6. Filter accounts with balance greater than 1000
SELECT * FROM accounts
WHERE balance > 1000;

-- 7. Sort accounts by balance in descending order
SELECT * FROM accounts
ORDER BY balance DESC;

-- 8. Retrieve a specific account
SELECT * FROM accounts
WHERE account_number = 101;

-- 9. Sort accounts by balance in ascending order
SELECT * FROM accounts
ORDER BY balance ASC;

-- 10. Filter accounts with balance between 1000 and 3000
SELECT * FROM accounts
WHERE balance BETWEEN 1000 AND 3000;
