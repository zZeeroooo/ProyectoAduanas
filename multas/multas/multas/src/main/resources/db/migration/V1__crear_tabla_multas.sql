CREATE TABLE multas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    infracciones VARCHAR(255) NOT NULL,
    monto DOUBLE,
    motivo VARCHAR(255) NOT NULL,
    fecha DATE NOT NULL
);
