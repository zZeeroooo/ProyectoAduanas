    CREATE TABLE mensajeria(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    remitente VARCHAR(200),
    nombre VARCHAR(100) NOT NULL,
    pais_origen VARCHAR(200),
    fecha_ingreso DATE,
    estado VARCHAR(100)
    )