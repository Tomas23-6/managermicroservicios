CREATE TABLE productor(
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          rut VARCHAR(20) NOT NULL UNIQUE,
                          email VARCHAR(100) NOT NULL,
                          telefono VARCHAR(20),
                          clasificacion VARCHAR(50) NOT NULL
);

INSERT INTO productor (nombre, rut, email, telefono, clasificacion)
VALUES ('Ganadera del Sur S.A.', '76543210-K', 'contacto@ganaderasur.cl', '+56911223344', 'Alto');