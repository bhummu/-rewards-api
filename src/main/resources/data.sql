INSERT INTO customers (id, name) VALUES (101, 'Alex');
INSERT INTO customers (id, name) VALUES (102, 'Bhumika');

INSERT INTO transactions (id, customer_id, amount, transaction_date)
VALUES (1, 101, 120.00, '2026-02-10');

INSERT INTO transactions (id, customer_id, amount, transaction_date)
VALUES (2, 101, 70.00, '2026-03-15');

INSERT INTO transactions (id, customer_id, amount, transaction_date)
VALUES (3, 102, 200.00, '2026-04-05');