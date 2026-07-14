CREATE TABLE vacunas_vitaminas (
                                   id INT AUTO_INCREMENT PRIMARY KEY,
                                   nombre VARCHAR(100) NOT NULL UNIQUE,
                                   tipo VARCHAR(30) NOT NULL,
                                   laboratorio VARCHAR(100) NOT NULL,
                                   dosis_ml DOUBLE NOT NULL,
                                   dias_carencia INT NOT NULL DEFAULT 0
);

INSERT INTO vacunas_vitaminas (nombre, tipo, laboratorio, dosis_ml, dias_carencia)
VALUES ('Covexin 10', 'Vacuna', 'Zoetis', 2.0, 21);

INSERT INTO vacunas_vitaminas (nombre, tipo, laboratorio, dosis_ml, dias_carencia)
VALUES ('Vigantol ADE', 'Vitamina', 'Bayer', 5.0, 0);