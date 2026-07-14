CREATE TABLE enfermedades (
                              id INT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(100) NOT NULL UNIQUE,
                              sintomas_principales VARCHAR(255) NOT NULL,
                              severidad_base VARCHAR(30) NOT NULL,
                              es_contagiosa BOOLEAN NOT NULL DEFAULT FALSE
);

-- Inserción inicial obligatoria por rúbrica
INSERT INTO enfermedades (nombre, sintomas_principales, severidad_base, es_contagiosa)
VALUES ('Fiebre Aftosa', 'Llagas en la boca y pezuñas, babeo excesivo, cojera', 'Alta', TRUE);