CREATE TABLE notificaciones (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                mensaje VARCHAR(255) NOT NULL,
                                fecha_envio DATE NOT NULL,
                                estado VARCHAR(30) NOT NULL DEFAULT 'PENDIENTE',
                                productor_id INT NOT NULL
);

-- Inserción inicial obligatoria por rúbrica
INSERT INTO notificaciones (mensaje, fecha_envio, estado, productor_id)
VALUES ('Recordatorio: Próxima semana corresponde vacunación contra la Fiebre Aftosa.', '2026-05-22', 'ENVIADO', 1);