-- ============================================================
-- FIDECOMPRO - BASE DE DATOS
-- Proyecto Final Programación Cliente / Servidor
-- ============================================================
--
-- Base de datos utilizada:
-- FideCompro
--
-- Ubicación utilizada durante el desarrollo:
-- C:\Apache\DerbyDatabases\FideCompro
--
-- URL JDBC:
-- jdbc:derby://localhost:1527/FideCompro
--
-- IMPORTANTE:
-- Este script debe ejecutarse sobre una base de datos
-- FideCompro previamente creada y vacía.
-- ============================================================


-- ============================================================
-- TABLA CLIENTES
-- ============================================================

CREATE TABLE CLIENTES (
    IDCLIENTE INT GENERATED ALWAYS AS IDENTITY
        (START WITH 1, INCREMENT BY 1) PRIMARY KEY,
    NOMBRE VARCHAR(100),
    TELEFONO VARCHAR(30),
    CORREO VARCHAR(100),
    DIRECCION VARCHAR(200)
);


-- ============================================================
-- TABLA PRODUCTOS
-- ============================================================

CREATE TABLE PRODUCTOS (
    CODIGO INT GENERATED ALWAYS AS IDENTITY
        (START WITH 1, INCREMENT BY 1) PRIMARY KEY,
    NOMBRE VARCHAR(100),
    CATEGORIA VARCHAR(100),
    PRECIO DECIMAL(12,2),
    CANTIDAD INT
);


-- ============================================================
-- TABLA USUARIOS
-- ============================================================

CREATE TABLE USUARIOS (
    IDUSUARIO INT GENERATED ALWAYS AS IDENTITY
        (START WITH 1, INCREMENT BY 1) PRIMARY KEY,
    NOMBREUSUARIO VARCHAR(100),
    CONTRASENA VARCHAR(100),
    ROL VARCHAR(30)
);


-- ============================================================
-- TABLA FACTURAS
-- ============================================================

CREATE TABLE FACTURAS (
    NUMEROFACTURA INT GENERATED ALWAYS AS IDENTITY
        (START WITH 1, INCREMENT BY 1) PRIMARY KEY,
    FECHA DATE,
    IDCLIENTE INT,
    SUBTOTAL DECIMAL(12,2),
    IMPUESTO DECIMAL(12,2),
    TOTAL DECIMAL(12,2),

    FOREIGN KEY (IDCLIENTE)
        REFERENCES CLIENTES(IDCLIENTE)
);


-- ============================================================
-- TABLA DETALLEFACTURA
-- ============================================================

CREATE TABLE DETALLEFACTURA (
    IDDETALLE INT GENERATED ALWAYS AS IDENTITY
        (START WITH 1, INCREMENT BY 1) PRIMARY KEY,
    NUMEROFACTURA INT,
    CODIGO INT,
    CANTIDAD INT,
    PRECIOUNITARIO DECIMAL(12,2),
    SUBTOTAL DECIMAL(12,2),

    FOREIGN KEY (NUMEROFACTURA)
        REFERENCES FACTURAS(NUMEROFACTURA),

    FOREIGN KEY (CODIGO)
        REFERENCES PRODUCTOS(CODIGO)
);


-- ============================================================
-- USUARIO ADMINISTRADOR INICIAL
-- ============================================================
-- Este usuario permite realizar el primer inicio de sesión
-- después de crear la base de datos.

INSERT INTO USUARIOS
    (NOMBREUSUARIO, CONTRASENA, ROL)
VALUES
    ('admin', 'admin123', 'Administrador');
