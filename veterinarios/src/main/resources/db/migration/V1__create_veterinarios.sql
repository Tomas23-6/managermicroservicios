CREATE TABLE veterinarios (
                              id INT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(100) NOT NULL,
                              licencia_profesional VARCHAR(50) NOT NULL UNIQUE,
                              especialidad VARCHAR(100) NOT NULL,
                              telefono VARCHAR(20)
);

-- Inserción inicial obligatoria por rúbrica
INSERT INTO veterinarios (nombre, licencia_profesional, especialidad, telefono)
VALUES ('Dr. Carlos Mendoza', 'MED-VET-4432', 'Grandes Animales y Reproducción', '+56988776655');