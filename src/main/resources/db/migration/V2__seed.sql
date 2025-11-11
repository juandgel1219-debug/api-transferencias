INSERT INTO cuenta (numero, saldo) VALUES
('001', 1000.00),
('002', 800.00),
('003', 1200.00),
('004', 500.00)
ON CONFLICT (numero) DO NOTHING;
