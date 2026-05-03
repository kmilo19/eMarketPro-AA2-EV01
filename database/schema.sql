-- ============================================================
-- Script de creacion de la base de datos eMarketPro
-- Evidencia GA7-220501096-AA2-EV01 - SENA
-- ============================================================

DROP DATABASE IF EXISTS emarketpro_db;
CREATE DATABASE emarketpro_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE emarketpro_db;

-- ============================================================
-- Tabla: producto
-- ============================================================
CREATE TABLE producto (
    id_producto       INT AUTO_INCREMENT PRIMARY KEY,
    nombre_articulo   VARCHAR(100)   NOT NULL,
    precio_unitario   DECIMAL(12, 2) NOT NULL CHECK (precio_unitario >= 0),
    cantidad_stock    INT            NOT NULL DEFAULT 0 CHECK (cantidad_stock >= 0),
    activo            BOOLEAN        NOT NULL DEFAULT TRUE,
    fecha_creacion    TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- Tabla: cliente
-- ============================================================
CREATE TABLE cliente (
    id_cliente        INT AUTO_INCREMENT PRIMARY KEY,
    nombre_cliente    VARCHAR(100)   NOT NULL,
    correo            VARCHAR(120)   NOT NULL UNIQUE,
    telefono          VARCHAR(20),
    activo            BOOLEAN        NOT NULL DEFAULT TRUE,
    fecha_creacion    TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================================
-- Tabla: venta (relacion entre producto y cliente)
-- ============================================================
CREATE TABLE venta (
    id_venta          INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente        INT            NOT NULL,
    id_producto       INT            NOT NULL,
    cantidad          INT            NOT NULL CHECK (cantidad > 0),
    total             DECIMAL(12, 2) NOT NULL CHECK (total >= 0),
    fecha_venta       TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    activo            BOOLEAN        NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_venta_cliente  FOREIGN KEY (id_cliente)  REFERENCES cliente(id_cliente),
    CONSTRAINT fk_venta_producto FOREIGN KEY (id_producto) REFERENCES producto(id_producto)
) ENGINE=InnoDB;

-- ============================================================
-- Indices para optimizacion de consultas
-- ============================================================
CREATE INDEX idx_producto_activo ON producto(activo);
CREATE INDEX idx_cliente_activo  ON cliente(activo);
CREATE INDEX idx_venta_activo    ON venta(activo);
CREATE INDEX idx_venta_cliente   ON venta(id_cliente);
CREATE INDEX idx_venta_producto  ON venta(id_producto);

-- ============================================================
-- Datos de prueba (seed)
-- ============================================================
INSERT INTO producto (nombre_articulo, precio_unitario, cantidad_stock) VALUES
    ('Laptop Lenovo IdeaPad 3',     2500000.00, 15),
    ('Mouse Logitech M170',           45000.00, 80),
    ('Teclado Mecanico Redragon',    180000.00, 25),
    ('Monitor Samsung 24 pulgadas',  850000.00, 12),
    ('Audifonos JBL Tune 510BT',     220000.00, 40);

INSERT INTO cliente (nombre_cliente, correo, telefono) VALUES
    ('Cristian Camilo Bravo',  'cristian.bravo@example.com',  '3001234567'),
    ('Samuel Alejandro Castillo', 'samuel.castillo@example.com', '3017654321'),
    ('Andrea Lucia Ramirez',   'andrea.ramirez@example.com',  '3024567890'),
    ('Juan Pablo Martinez',    'juan.martinez@example.com',   '3009876543');

INSERT INTO venta (id_cliente, id_producto, cantidad, total) VALUES
    (1, 1, 1, 2500000.00),
    (2, 3, 2,  360000.00),
    (3, 2, 3,  135000.00);
