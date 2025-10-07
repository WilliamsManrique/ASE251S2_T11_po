CREATE DATABASE IF NOT EXISTS sistema_productos;
USE sistema_productos;

CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO productos (nombre, precio, stock) VALUES
('Laptop HP Pavilion', 1500.00, 10),
('Mouse Inalámbrico Logitech', 25.50, 50),
('Teclado Mecánico Redragon', 45.00, 30),
('Monitor Samsung 24"', 300.00, 15),
('Impresora Epson L3150', 200.00, 8);