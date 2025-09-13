DROP DATABASE IF EXISTS DB_Repuestos;
CREATE DATABASE DB_Repuestos;
USE DB_Repuestos;

CREATE TABLE clientes (
    codigo_cliente INT AUTO_INCREMENT,
    nombre VARCHAR(50),
    apellido VARCHAR(50),
    correo VARCHAR(100),
    telefono VARCHAR(15),
    PRIMARY KEY (codigo_cliente)
);

CREATE TABLE proveedores (
    codigo_proveedor INT AUTO_INCREMENT,
    nombre_proveedor VARCHAR(50),
    contacto VARCHAR(50),
    telefono VARCHAR(15),
    PRIMARY KEY (codigo_proveedor)
);

CREATE TABLE productos (
    codigo_producto INT AUTO_INCREMENT,
    nombre_producto VARCHAR(50),
    descripcion VARCHAR(100),
    precio DECIMAL(10,2),
    stock INT,
    codigo_proveedor INT,
    PRIMARY KEY (codigo_producto),
    FOREIGN KEY (codigo_proveedor) REFERENCES proveedores(codigo_proveedor) ON DELETE CASCADE
);

CREATE TABLE ventas (
    codigo_venta INT AUTO_INCREMENT,
    codigo_cliente INT,
    codigo_producto INT,
    cantidad INT,
    fecha DATE,
    PRIMARY KEY (codigo_venta),
    FOREIGN KEY (codigo_cliente) REFERENCES clientes(codigo_cliente) ON DELETE CASCADE,
    FOREIGN KEY (codigo_producto) REFERENCES productos(codigo_producto) ON DELETE CASCADE
);

-- Clientes
INSERT INTO clientes (nombre, apellido, correo, telefono) VALUES
('Camila', 'Morales', 'camila.morales@gmail.com', '3011234567'),
('Esteban', 'Vargas', 'esteban.vargas@gmail.com', '3012345678'),
('Valentina', 'Ríos', 'valentina.rios@gmail.com', '3013456789'),
('Sebastián', 'Mejía', 'sebastian.mejia@gmail.com', '3014567890'),
('Isabella', 'Cano', 'isabella.cano@gmail.com', '3015678901'),
('Mateo', 'Ortega', 'mateo.ortega@gmail.com', '3016789012'),
('Daniela', 'Navarro', 'daniela.navarro@gmail.com', '3017890123'),
('Tomás', 'Salazar', 'tomas.salazar@gmail.com', '3018901234'),
('Lucía', 'Pineda', 'lucia.pineda@gmail.com', '3019012345'),
('Andrés', 'Muñoz', 'andres.munoz@gmail.com', '3020123456');

SELECT * FROM clientes;

-- Proveedores
INSERT INTO proveedores (nombre_proveedor, contacto, telefono) VALUES
('SpeedParts S.A.S', 'Alberto Mendoza', '3121111122'),
('Repuestera Bogotá', 'Natalia Rueda', '3122222233'),
('AutoZoom Repuestos', 'Camilo Bonilla', '3123333344'),
('Mundo Motor', 'Laura Beltrán', '3124444455'),
('Repuestos El Rápido', 'Ricardo Castaño', '3125555566'),
('FullCar Supplies', 'Julieth Zamora', '3126666677'),
('Autotecnia', 'Mauricio Páez', '3127777788'),
('Distribuidora Eléctrica', 'Tatiana Niño', '3128888899'),
('RefaMotor Ltda.', 'Javier Rocha', '3129999900'),
('EquipAuto S.A.', 'Sandra Cifuentes', '3130000011');

SELECT * FROM proveedores;

-- Productos
INSERT INTO productos (nombre_producto, descripcion, precio, stock, codigo_proveedor) VALUES
('Limpiaparabrisas', 'Limpiador de 22 pulgadas', 18.50, 40, 1),
('Sensor de oxígeno', 'Sensor universal para vehículos', 35.00, 30, 2),
('Líquido de frenos DOT4', 'Botella de 500ml', 7.20, 120, 3),
('Termostato', 'Compatible con varios modelos', 22.00, 25, 4),
('Kit de embrague', 'Kit completo para sedán', 160.00, 10, 5),
('Bobina de encendido', 'Bobina individual de alto rendimiento', 48.00, 35, 6),
('Alternador', 'Alternador de 90A', 200.00, 8, 7),
('Sensor de temperatura', 'Sensor para sistema de enfriamiento', 14.50, 60, 8),
('Tapas de válvulas', 'Juego de tapas universales', 9.99, 50, 9),
('Llanta Rin 15', 'Llanta radial de alto desempeño', 250.00, 12, 10);

SELECT * FROM productos;

-- Ventas
INSERT INTO ventas (codigo_cliente, codigo_producto, cantidad, fecha) VALUES
(1, 2, 1, '2025-08-15'),
(2, 4, 2, '2025-08-16'),
(3, 1, 3, '2025-08-17'),
(4, 5, 1, '2025-08-18'),
(5, 3, 4, '2025-08-19'),
(6, 6, 1, '2025-08-20'),
(7, 7, 2, '2025-08-21'),
(8, 8, 1, '2025-08-22'),
(9, 9, 1, '2025-08-23'),
(10, 10, 2, '2025-08-24');

SELECT * FROM ventas;
