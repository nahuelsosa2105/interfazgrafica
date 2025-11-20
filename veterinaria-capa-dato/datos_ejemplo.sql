USE veterinaria;

-- Limpiar tablas si tienen datos previos (opcional, comentar si no quieres borrar datos existentes)
-- DELETE FROM ventas;
-- DELETE FROM citas;
-- DELETE FROM productos;
-- DELETE FROM veterinarios;
-- DELETE FROM clientes;
-- ALTER TABLE ventas AUTO_INCREMENT = 1;
-- ALTER TABLE citas AUTO_INCREMENT = 1;
-- ALTER TABLE productos AUTO_INCREMENT = 1;
-- ALTER TABLE veterinarios AUTO_INCREMENT = 1;
-- ALTER TABLE clientes AUTO_INCREMENT = 1;

-- Insertar Clientes de ejemplo
INSERT INTO clientes (id, nombre, apellido, dni, telefono, direccion, correo) VALUES
(1, 'Juan', 'Pérez', '12345678', '1123456789', 'Av. Corrientes 1234', 'juan.perez@email.com'),
(2, 'María', 'González', '23456789', '1123456790', 'Av. Santa Fe 567', 'maria.gonzalez@email.com'),
(3, 'Carlos', 'Rodríguez', '34567890', '1123456791', 'Av. Córdoba 890', 'carlos.rodriguez@email.com'),
(4, 'Ana', 'Martínez', '45678901', '1123456792', 'Av. Libertador 234', 'ana.martinez@email.com'),
(5, 'Luis', 'Fernández', '56789012', '1123456793', 'Av. Rivadavia 456', 'luis.fernandez@email.com');

-- Insertar Veterinarios de ejemplo
INSERT INTO veterinarios (id, matricula, nombre, apellido, dni, telefono, direccion) VALUES
(1, 'VET001', 'Dr. Roberto', 'López', '11111111', '1123456001', 'Av. Cabildo 1000'),
(2, 'VET002', 'Dra. Laura', 'Sánchez', '22222222', '1123456002', 'Av. Juramento 2000'),
(3, 'VET003', 'Dr. Pablo', 'Torres', '33333333', '1123456003', 'Av. Monroe 3000'),
(4, 'VET004', 'Dra. Sofía', 'Ramírez', '44444444', '1123456004', 'Av. Libertador 4000'),
(5, 'VET005', 'Dr. Diego', 'Morales', '55555555', '1123456005', 'Av. Santa Fe 5000');

-- Insertar Productos de ejemplo
INSERT INTO productos (id, codigo, nombre, precio, stock) VALUES
(1, 'PROD001', 'Alimento Balanceado Premium 15kg', 8500.00, 20),
(2, 'PROD002', 'Alimento Balanceado Standard 15kg', 6500.00, 30),
(3, 'PROD003', 'Juguete Hueso de Goma', 2500.00, 15),
(4, 'PROD004', 'Collar Ajustable', 1800.00, 25),
(5, 'PROD005', 'Correa Retráctil', 3200.00, 18),
(6, 'PROD006', 'Shampoo Antipulgas 500ml', 4500.00, 12),
(7, 'PROD007', 'Cepillo para Mascotas', 1200.00, 22),
(8, 'PROD008', 'Plato Comedero Doble', 2800.00, 10),
(9, 'PROD009', 'Cama para Perro Mediana', 7500.00, 8),
(10, 'PROD010', 'Arenero para Gato', 5500.00, 14);

-- Insertar Citas de ejemplo
INSERT INTO citas (fecha, especialidad, cliente_id, veterinario_id, motivo) VALUES
('2025-11-20', 'CLINICA', 1, 1, 'Control anual y vacunación'),
('2025-11-21', 'VACUNACION', 2, 2, 'Aplicación de vacuna antirrábica'),
('2025-11-22', 'DERMATOLOGIA', 3, 3, 'Consulta por alergia en la piel'),
('2025-11-23', 'ODONTOLOGIA', 4, 4, 'Limpieza dental'),
('2025-11-24', 'CIRUGIA', 5, 5, 'Castración programada'),
('2025-11-25', 'CLINICA', 1, 1, 'Control post-operatorio'),
('2025-11-26', 'VACUNACION', 2, 2, 'Segunda dosis de vacuna'),
('2025-11-27', 'DERMATOLOGIA', 3, 3, 'Control de tratamiento'),
('2025-11-28', 'ODONTOLOGIA', 4, 4, 'Extracción de diente'),
('2025-11-29', 'CLINICA', 5, 5, 'Consulta general');

-- Insertar Ventas de ejemplo
INSERT INTO ventas (producto_id, cantidad, fecha, precio_final) VALUES
(1, 2, '2025-11-17', 17000.00),
(2, 3, '2025-11-17', 19500.00),
(3, 1, '2025-11-17', 2500.00),
(4, 2, '2025-11-18', 3600.00),
(5, 1, '2025-11-18', 3200.00),
(6, 2, '2025-11-18', 9000.00),
(7, 3, '2025-11-19', 3600.00),
(8, 1, '2025-11-19', 2800.00),
(9, 1, '2025-11-19', 7500.00),
(10, 2, '2025-11-19', 11000.00),
(1, 1, '2025-11-20', 8500.00),
(2, 2, '2025-11-20', 13000.00),
(3, 2, '2025-11-20', 5000.00),
(4, 1, '2025-11-21', 1800.00),
(5, 2, '2025-11-21', 6400.00);

