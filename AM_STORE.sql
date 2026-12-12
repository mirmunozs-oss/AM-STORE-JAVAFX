-- 1. Limpieza previa (por si necesitas volver a ejecutar el script)
DROP TABLE PRODUCTO_ANIME CASCADE CONSTRAINTS;
DROP TABLE CLIENTE CASCADE CONSTRAINTS;

-- 2. Tabla de Clientes (Entidad relacionada C4)
CREATE TABLE CLIENTE (
    rut VARCHAR2(12) PRIMARY KEY,
    nombre_completo VARCHAR2(100) NOT NULL,
    telefono VARCHAR2(9) NOT NULL
);

-- 3. Tabla de Productos Anime (Clase base + subclases Manga y Figura)
CREATE TABLE PRODUCTO_ANIME (
    codigo_producto VARCHAR2(8) PRIMARY KEY,
    nombre_producto VARCHAR2(100) NOT NULL,
    precio_base NUMBER(10) NOT NULL,
    estado VARCHAR2(20) NOT NULL,
    tipo_producto VARCHAR2(10) NOT NULL, -- 'MANGA' o 'FIGURA'
    
    -- Atributos propios de Manga
    editorial VARCHAR2(30),
    es_edicion_especial NUMBER(1), -- 1 = Sí, 0 = No
    
    -- Atributos propios de FiguraColeccionable
    escala VARCHAR2(20),
    con_caja_original NUMBER(1),   -- 1 = Sí, 0 = No
    
    -- Clave foránea hacia Cliente
    rut_cliente VARCHAR2(12) NOT NULL,
    
    CONSTRAINT fk_producto_cliente FOREIGN KEY (rut_cliente) REFERENCES CLIENTE(rut),
    CONSTRAINT chk_estado CHECK (estado IN ('Reservado', 'En tienda', 'Entregado')),
    CONSTRAINT chk_tipo CHECK (tipo_producto IN ('MANGA', 'FIGURA'))
);

-- 4. Datos ficticios de prueba (Cumple C8)
INSERT INTO CLIENTE (rut, nombre_completo, telefono) VALUES ('19456789-2', 'Camila Rojas', '987654321');
INSERT INTO CLIENTE (rut, nombre_completo, telefono) VALUES ('20123456-K', 'Matias Soto', '912345678');

INSERT INTO PRODUCTO_ANIME (codigo_producto, nombre_producto, precio_base, estado, tipo_producto, editorial, es_edicion_especial, escala, con_caja_original, rut_cliente)
VALUES ('AMS-1001', 'Chainsaw Man Tomo 1', 12000, 'Reservado', 'MANGA', 'Ivrea', 1, NULL, NULL, '19456789-2');

INSERT INTO PRODUCTO_ANIME (codigo_producto, nombre_producto, precio_base, estado, tipo_producto, editorial, es_edicion_especial, escala, con_caja_original, rut_cliente)
VALUES ('AMS-2001', 'Figura Gojo Satoru', 45000, 'En tienda', 'FIGURA', NULL, NULL, '1/7', 1, '20123456-K');

COMMIT;
DELETE FROM CLIENTE WHERE rut = '12345678-9';
COMMIT;