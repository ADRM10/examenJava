CREATE DATABASE IF NOT EXISTS bruma_austral_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE bruma_austral_db;

CREATE TABLE IF NOT EXISTS cliente (
        rut                 VARCHAR(10) PRIMARY KEY,
        nombre_completo     VARCHAR(100) NOT NULL,
        telefono            NUMERIC(9) NOT NULL,
        correo              VARCHAR(100) NOT NULL
    );

CREATE TABLE IF NOT EXISTS pedido (
        codigo              VARCHAR(8) PRIMARY KEY,
        tipo                VARCHAR(15) NOT NULL,
        variedad            VARCHAR(100) NOT NULL,
        origen              VARCHAR(30) NOT NULL,
        intensidad          INT NOT NULL,
        estado              VARCHAR(30) NOT NULL,
        rut_cliente         VARCHAR(10) NOT NULL,
        gramos              DOUBLE NULL,                -- CAFE GRANO
        nivel_tueste        VARCHAR(20) NULL,           -- CAFE GRANO
        cantidad_bolsas     INT NULL,                   -- CAFE MOLIDO
        tipo_molienda       VARCHAR(20) NULL,           -- CAFE MOLIDO
        cantidad_cajas      INT NULL,                   -- CAPSULAS
        compatibilidad      VARCHAR(20) NULL,           -- CAPSULAS
        CONSTRAINT fk_pedido_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente (rut)
    );

INSERT INTO cliente (rut, nombre_completo, telefono, correo)
    VALUES
        ('20098591-5','Alex Sandoval',995109216,'alex.sdoval@gmail.com'),
        ('12312312-3','Jacobo Negro',123123123,'lautner@gmail.com'),
        ('12345678-9','Eduardo Cullen',123456789,'cullen@gmail.com'),
        ('98765432-1','Bella Suan',987654321,'stewart@gmail.com');

INSERT INTO pedido
    (codigo,tipo,variedad,origen,intensidad,estado,rut_cliente,gramos,nivel_tueste,cantidad_bolsas,tipo_molienda,cantidad_cajas,compatibilidad)
    VALUES
        ('CAF-0001','Café Grano', 'Arábica', 'COLOMBIA',5, 'RECIBIDO', '20098591-5',500, 'OSCURO', NULL,NULL,NULL,NULL),
        ('CAF-0002','Café Molido', 'Robusta', 'ETIOPIA',7, 'EN_PREPARACION', '12312312-3',NULL, NULL, 4,'PRENSA',NULL,NULL),
        ('CAF-0003','Cápsulas', 'Robusta', 'BRASIL',3, 'EN_PREPARACION', '12312312-3',NULL, NULL, NULL,NULL,5,'NESPRESSO'),
        ('CAF-0004','Café Grano', 'Robusta', 'COLOMBIA',5, 'ENTREGADO', '12345678-9',1500, 'MEDIO', NULL,NULL,NULL,NULL);
