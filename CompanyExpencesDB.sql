CREATE DATABASE IF NOT EXISTS company_expense
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
USE company_expense;

CREATE TABLE IF NOT EXISTS departments (
  dept_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL UNIQUE,
  budget DECIMAL(15,2) NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL,
  department BIGINT,
  FOREIGN KEY (department) REFERENCES departments(dept_id)
);

CREATE TABLE IF NOT EXISTS expenses (
  expense_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(200) NOT NULL,
  category VARCHAR(100) NOT NULL,
  amount DECIMAL(15,2) NOT NULL,
  date DATE NOT NULL,
  description TEXT,
  user_id BIGINT,
  dept_id BIGINT,
  payment_method VARCHAR(50),
  FOREIGN KEY (user_id) REFERENCES users(user_id),
  FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

CREATE TABLE IF NOT EXISTS audit_logs (
  log_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT,
  action VARCHAR(255) NOT NULL,
  timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

INSERT INTO departments(name, budget) VALUES
 ('Engineering', 500000.00),
 ('Marketing', 300000.00),
 ('Sales', 400000.00)
ON DUPLICATE KEY UPDATE name=VALUES(name);

/* Example admin user (you must set a real hashed password later).
   For now, you can register via the frontend or insert a user with any hash.
   If you only need to call APIs from the frontend, headers X-Role/X-User-Id are used. */
INSERT INTO users(name,email,password_hash,role,department)
VALUES ('Admin User','admin@example.com','demo-placeholder-hash','Admin', NULL)
ON DUPLICATE KEY UPDATE email=VALUES(email);

INSERT INTO expenses(title,category,amount,date,description,user_id,dept_id,payment_method) VALUES
 ('AWS EC2', 'Cloud', 1200.00, DATE_SUB(CURDATE(), INTERVAL 10 DAY), 'Monthly EC2', 1, 1, 'Card'),
 ('Google Ads', 'Advertising', 3000.00, DATE_SUB(CURDATE(), INTERVAL 20 DAY), 'Lead gen', 1, 2, 'Card'),
 ('Travel NYC', 'Travel', 850.50, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'Client meet', 1, 3, 'Reimbursement');
 
 SELECT * FROM expenses;
 SELECT * FROM users;