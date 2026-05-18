CREATE TABLE inspecciones(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    inspecciones_realizadas VARCHAR(200),
    resultado VARCHAR(100),
    observaciones VARCHAR(300),
    riesgo VARCHAR(100)
);