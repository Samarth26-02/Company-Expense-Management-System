INSERT INTO departments(name, budget) VALUES
 ('Engineering', 500000.00),
 ('Marketing', 300000.00),
 ('Sales', 400000.00)
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- Example admin user (password: admin123 hashed at runtime expected)
-- Insert raw temporary password hash for demo only
INSERT INTO users(name,email,password_hash,role,department)
VALUES ('Admin User','admin@example.com','demo-placeholder-hash','Admin', NULL)
ON DUPLICATE KEY UPDATE email=VALUES(email);

-- Sample expenses
INSERT INTO expenses(title,category,amount,date,description,user_id,dept_id,payment_method) VALUES
 ('AWS EC2', 'Cloud', 1200.00, DATE_SUB(CURDATE(), INTERVAL 10 DAY), 'Monthly EC2', 1, 1, 'Card'),
 ('Google Ads', 'Advertising', 3000.00, DATE_SUB(CURDATE(), INTERVAL 20 DAY), 'Lead gen', 1, 2, 'Card'),
 ('Travel NYC', 'Travel', 850.50, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'Client meet', 1, 3, 'Reimbursement');


