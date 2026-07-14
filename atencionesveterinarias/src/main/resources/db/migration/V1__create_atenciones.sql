CREATE TABLE atenciones_veterinarias (
                                         id INT AUTO_INCREMENT PRIMARY KEY,
                                         fecha_aplicacion DATE NOT NULL,
                                         observaciones VARCHAR(255),
                                         ganado_id INT NOT NULL,
                                         vacuna_vitamina_id INT NOT NULL
);

-- Inserción inicial obligatoria por rúbrica
INSERT INTO atenciones_veterinarias (fecha_aplicacion, observaciones, ganado_id, vacuna_vitamina_id)
VALUES ('2026-05-22', 'Inoculación de refuerzo invernal sin reacciones adversas', 1, 1);