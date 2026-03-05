-- GFPI-F-135 V04 | Tienda de Bicicletas
-- Script MySQL: Tablas + Relaciones + CRUD básico

CREATE DATABASE IF NOT EXISTS tienda_bicicletas;
USE tienda_bicicletas;

-- CLIENTE
CREATE TABLE IF NOT EXISTS cliente (
  documento VARCHAR(20) PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  telefono VARCHAR(20) NOT NULL
);

-- BICICLETA
CREATE TABLE IF NOT EXISTS bicicleta (
  codigo VARCHAR(20) PRIMARY KEY,
  marca VARCHAR(50) NOT NULL,
  modelo VARCHAR(50) NOT NULL,
  tipo ENUM('Montaña','Ruta','Urbana') NOT NULL,
  precio DECIMAL(12,2) NOT NULL,
  inventario INT NOT NULL CHECK (inventario >= 0)
);

-- VENTA
CREATE TABLE IF NOT EXISTS venta (
  id INT AUTO_INCREMENT PRIMARY KEY,
  fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  total DECIMAL(12,2) NOT NULL DEFAULT 0,
  documento_cliente VARCHAR(20) NOT NULL,
  CONSTRAINT fk_venta_cliente
    FOREIGN KEY (documento_cliente) REFERENCES cliente(documento)
    ON UPDATE CASCADE ON DELETE RESTRICT
);

-- VENTA_DETALLE (para registrar cantidad y bicicleta)
CREATE TABLE IF NOT EXISTS venta_detalle (
  id INT AUTO_INCREMENT PRIMARY KEY,
  venta_id INT NOT NULL,
  bicicleta_codigo VARCHAR(20) NOT NULL,
  cantidad INT NOT NULL CHECK (cantidad > 0),
  precio_unitario DECIMAL(12,2) NOT NULL,
  subtotal DECIMAL(12,2) NOT NULL,
  CONSTRAINT fk_detalle_venta
    FOREIGN KEY (venta_id) REFERENCES venta(id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_detalle_bici
    FOREIGN KEY (bicicleta_codigo) REFERENCES bicicleta(codigo)
    ON UPDATE CASCADE ON DELETE RESTRICT
);

-- =========================
-- INSERT (ejemplos)
-- =========================
INSERT INTO cliente (documento, nombre, telefono)
VALUES
('1001', 'Ana Pérez', '3001234567'),
('1002', 'Luis Gómez', '3018887777');

INSERT INTO bicicleta (codigo, marca, modelo, tipo, precio, inventario)
VALUES
('B001', 'GW', 'Hawk', 'Montaña', 1800000, 5),
('B002', 'Specialized', 'Allez', 'Ruta', 4200000, 2),
('B003', 'Trek', 'CityRide', 'Urbana', 2500000, 3);

-- =========================
-- SELECT
-- =========================
SELECT * FROM cliente;
SELECT * FROM bicicleta;

-- Ver ventas con cliente
SELECT v.id, v.fecha, v.total, c.documento, c.nombre
FROM venta v
JOIN cliente c ON c.documento = v.documento_cliente;

-- =========================
-- UPDATE
-- =========================
-- Actualizar inventario (sumar 2)
UPDATE bicicleta SET inventario = inventario + 2 WHERE codigo = 'B001';

-- Cambiar teléfono de un cliente
UPDATE cliente SET telefono = '3000000000' WHERE documento = '1001';

-- =========================
-- DELETE
-- =========================
-- Eliminar bicicleta (solo si no está en detalles de venta)
DELETE FROM bicicleta WHERE codigo = 'B003';
