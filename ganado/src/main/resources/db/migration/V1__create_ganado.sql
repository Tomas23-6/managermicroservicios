CREATE TABLE ganado (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        diio VARCHAR(30) NOT NULL UNIQUE,
                        especie VARCHAR(50) NOT NULL,
                        raza VARCHAR(50) NOT NULL,
                        peso_kilos DOUBLE NOT NULL,
                        propiedad_id INT NOT NULL
);

INSERT INTO ganado (diio, especie, raza, peso_kilos, propiedad_id)
VALUES ('DIIO-98765', 'Bovino', 'Angus', 450.2, 1);