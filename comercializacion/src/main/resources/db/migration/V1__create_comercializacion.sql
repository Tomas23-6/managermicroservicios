CREATE TABLE comercializaciones (
                                    id INT AUTO_INCREMENT PRIMARY KEY,
                                    codigo_transaccion VARCHAR(50) NOT NULL UNIQUE,
                                    fecha_venta DATE NOT NULL,
                                    monto_total DOUBLE NOT NULL,
                                    comprador VARCHAR(150) NOT NULL,
                                    ganado_id INT NOT NULL
);

-- Inserción inicial obligatoria por rúbrica
INSERT INTO comercializaciones (codigo_transaccion, fecha_venta, monto_total, comprador, ganado_id)
VALUES ('TRX-2026-001', '2026-05-22', 850000.0, 'Distribuidora Carnes del Norte', 1);