CREATE TABLE citas_veterinarias (
                                    id INT AUTO_INCREMENT PRIMARY KEY,
                                    fecha_cita DATE NOT NULL,
                                    motivo VARCHAR(255) NOT NULL,
                                    diagnostico VARCHAR(255),
                                    ganado_id INT NOT NULL,
                                    veterinario_id INT NOT NULL
);

-- Inserción inicial obligatoria por rúbrica
INSERT INTO citas_veterinarias (fecha_cita, motivo, diagnostico, ganado_id, veterinario_id)
VALUES ('2026-05-25', 'Control reproductivo ecográfico', 'Preñez confirmada', 1, 1);