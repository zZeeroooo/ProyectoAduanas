CREATE TABLE alimentos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(100),
    cantidad INT,
    unidad_medida VARCHAR(50),
    pais_origen VARCHAR(100),
    fecha_ingreso DATE,
    estado VARCHAR(50)
);