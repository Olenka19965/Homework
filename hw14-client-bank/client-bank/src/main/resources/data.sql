-- Роботодавці
INSERT INTO employers (name, address) VALUES ('Google', '1600 Amphitheatre Parkway, CA');
INSERT INTO employers (name, address) VALUES ('Microsoft', 'One Microsoft Way, WA');
INSERT INTO employers (name, address) VALUES ('Amazon', '410 Terry Ave N, Seattle, WA');

-- Клієнти
INSERT INTO customers (name, email, age) VALUES ('John Doe', 'john@example.com', 30);
INSERT INTO customers (name, email, age) VALUES ('Jane Smith', 'jane@example.com', 25);
INSERT INTO customers (name, email, age) VALUES ('Bob Johnson', 'bob@example.com', 40);

-- Рахунки
INSERT INTO accounts (number, currency, balance, customer_id) VALUES ('ACC1001', 'USD', 1000.0, 1);
INSERT INTO accounts (number, currency, balance, customer_id) VALUES ('ACC1002', 'EUR', 500.0, 1);
INSERT INTO accounts (number, currency, balance, customer_id) VALUES ('ACC1003', 'USD', 1500.0, 2);
INSERT INTO accounts (number, currency, balance, customer_id) VALUES ('ACC1004', 'GBP', 2000.0, 3);

-- Many-to-Many зв'язок клієнтів і роботодавців
INSERT INTO customer_employers (customer_id, employer_id) VALUES (1, 1);
INSERT INTO customer_employers (customer_id, employer_id) VALUES (1, 2);
INSERT INTO customer_employers (customer_id, employer_id) VALUES (2, 2);
INSERT INTO customer_employers (customer_id, employer_id) VALUES (3, 3);
