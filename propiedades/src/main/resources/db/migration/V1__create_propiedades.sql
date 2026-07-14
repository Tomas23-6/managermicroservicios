    CREATE TABLE propiedades(
                             id INT AUTO_INCREMENT PRIMARY KEY,
                             nombre VARCHAR(120) NOT NULL,
                             rol_avaluo VARCHAR(30) NOT NULL UNIQUE,
                             hectareas DOUBLE NOT NULL,
                             comuna VARCHAR(100) NOT NULL,
                             productor_id INT NOT NULL
);

-- Inserción inicial requerida por la rúbrica
INSERT INTO propiedades (nombre, rol_avaluo, hectareas, comuna, productor_id)
VALUES ('Fundo El Avellano', '1234-5', 150.5, 'Osorno', 1);