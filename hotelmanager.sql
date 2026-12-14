-- HotelManager | Ejecutar desde phpMyAdmin (Importar) o mysql -u root -p < hotelmanager.sql
-- Datos de ejemplo ficticios; no incluye huéspedes reales.
CREATE DATABASE IF NOT EXISTS hotelmanager CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hotelmanager;

CREATE TABLE IF NOT EXISTS pisos (
 id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
 numero INT NOT NULL UNIQUE,
 CONSTRAINT ck_piso_positivo CHECK (numero > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS habitaciones (
 id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
 codigo VARCHAR(20) NOT NULL UNIQUE,
 numero INT NOT NULL,
 piso_id BIGINT UNSIGNED NOT NULL,
 capacidad INT NOT NULL,
 tipo ENUM('ESTANDAR','SUPERIOR','SUITE') NOT NULL,
 caracteristica BOOLEAN NOT NULL DEFAULT FALSE,
 CONSTRAINT fk_habitacion_piso FOREIGN KEY(piso_id) REFERENCES pisos(id),
 CONSTRAINT uq_piso_numero UNIQUE(piso_id,numero),
 CONSTRAINT ck_numero_habitacion CHECK (numero > 0),
 CONSTRAINT ck_capacidad CHECK (capacidad > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS reservas (
 id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
 huesped VARCHAR(120) NOT NULL,
 documento VARCHAR(30) NOT NULL,
 habitacion_id BIGINT UNSIGNED NOT NULL,
 fecha_entrada DATE NOT NULL,
 fecha_salida DATE NOT NULL,
 CONSTRAINT fk_reserva_habitacion FOREIGN KEY(habitacion_id) REFERENCES habitaciones(id) ON DELETE RESTRICT,
 CONSTRAINT ck_fechas CHECK (fecha_salida > fecha_entrada),
 INDEX idx_reservas_habitacion_fechas(habitacion_id,fecha_entrada,fecha_salida),
 INDEX idx_reservas_documento(documento)
) ENGINE=InnoDB;

INSERT INTO pisos(numero) VALUES (1),(3),(5)
ON DUPLICATE KEY UPDATE numero=VALUES(numero);

INSERT INTO habitaciones(codigo,numero,piso_id,capacidad,tipo,caracteristica) VALUES
 ('HAB-E101',101,(SELECT id FROM pisos WHERE numero=1),2,'ESTANDAR',TRUE),
 ('HAB-E102',102,(SELECT id FROM pisos WHERE numero=1),2,'ESTANDAR',FALSE),
 ('HAB-S301',301,(SELECT id FROM pisos WHERE numero=3),3,'SUPERIOR',TRUE),
 ('HAB-S302',302,(SELECT id FROM pisos WHERE numero=3),2,'SUPERIOR',FALSE),
 ('HAB-L501',501,(SELECT id FROM pisos WHERE numero=5),4,'SUITE',TRUE),
 ('HAB-L502',502,(SELECT id FROM pisos WHERE numero=5),3,'SUITE',FALSE)
ON DUPLICATE KEY UPDATE codigo=VALUES(codigo);

-- Las reservas se crean desde JavaFX, como exige el flujo CRUD de la EFT.
