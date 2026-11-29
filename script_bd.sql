CREATE DATABASE IF NOT EXISTS tienda_libros;
USE tienda_libros;

CREATE TABLE clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    contrasena_hash VARCHAR(255) NOT NULL,
    direccion_envio VARCHAR(200) NOT NULL,
    telefono VARCHAR(10) NOT NULL,
    tipo_cliente ENUM('Regular', 'Premium') NOT NULL DEFAULT 'Regular',
    rol ENUM('ADMIN', 'CLIENTE') NOT NULL DEFAULT 'CLIENTE'
);

CREATE TABLE libros (
    isbn VARCHAR(13) PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(200) NOT NULL,
    anio_publicacion INT NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    editorial VARCHAR(100) NOT NULL,
    numero_paginas INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    cantidad_disponible INT NOT NULL,
    formato_libro ENUM('Físico', 'Digital') NOT NULL
);

CREATE TABLE compras (
    id_compra INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    fecha_compra DATETIME DEFAULT CURRENT_TIMESTAMP,
    subtotal DECIMAL(12,2) NOT NULL,
    total_impuestos DECIMAL(12,2) NOT NULL,
    descuento DECIMAL(12,2) NOT NULL,
    total_compra DECIMAL(12,2) NOT NULL,
    metodo_pago VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente)
);

CREATE TABLE detalle_compra (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_compra INT NOT NULL,
    isbn VARCHAR(13) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_compra) REFERENCES compras(id_compra),
    FOREIGN KEY (isbn) REFERENCES libros(isbn)
);

INSERT INTO clientes (nombre_completo, correo, contrasena_hash, direccion_envio, telefono, tipo_cliente, rol) 
VALUES ('Administrador', 'admin@tienda.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoO.1gC1gC1gC1gC1gC1gC1gC1gC1gC1gC', 'Oficina', '3001234567', 'Regular', 'ADMIN');