INSERT INTO productos (nombre, descripcion, precio, stock, created_at) VALUES
('Laptop Pro', 'Laptop de alto rendimiento 16GB RAM', 1299.99, 10, NOW()),
('Mouse Inalámbrico', 'Mouse ergonómico con receptor USB', 25.99, 50, NOW()),
('Teclado Mecánico', 'Teclado con switches Cherry MX Blue', 89.99, 30, NOW()),
('Monitor 27"', 'Monitor Full HD 144Hz', 349.99, 15, NOW()),
('Audífonos Bluetooth', 'Cancelación activa de ruido', 199.99, 25, NOW());

INSERT INTO clientes (nombre, apellido, email, telefono, created_at) VALUES
('Ana', 'García', 'ana.garcia@email.com', '3001234567', NOW()),
('Carlos', 'López', 'carlos.lopez@email.com', '3109876543', NOW()),
('María', 'Martínez', 'maria.martinez@email.com', '3205551234', NOW());

INSERT INTO pedidos (cliente_id, producto_id, cantidad, fecha_pedido) VALUES
(1, 1, 1, NOW()),
(1, 3, 2, NOW()),
(2, 2, 1, NOW()),
(3, 5, 1, NOW()),
(2, 4, 1, NOW());
