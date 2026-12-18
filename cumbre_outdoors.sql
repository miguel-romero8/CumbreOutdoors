CREATE DATABASE IF NOT EXISTS cumbre_outdoors

 CHARACTER SET utf8mb4

 COLLATE utf8mb4_unicode_ci;



USE cumbre_outdoors;



DROP TABLE IF EXISTS equipo_arriendo;

DROP TABLE IF EXISTS excursionista;



CREATE TABLE excursionista (

  rut VARCHAR(12) NOT NULL,

  nombre_completo VARCHAR(100) NOT NULL,

  telefono CHAR(9) NOT NULL,

  nivel_experiencia ENUM('Principiante', 'Intermedio', 'Avanzado') NOT NULL,

  PRIMARY KEY (rut)

);



CREATE TABLE equipo_arriendo (

  codigo VARCHAR(8) NOT NULL,

  tipo ENUM('CarpaExpedicion', 'MochilaTecnica') NOT NULL,

  marca VARCHAR(60) NOT NULL,

  dias_arriendo INT NOT NULL,

  garantia INT NOT NULL,

  estado ENUM('Reservado', 'En uso', 'Devuelto', 'Revisado') NOT NULL DEFAULT 'Reservado',

  rut_excursionista VARCHAR(12) NOT NULL,

  capacidad_personas INT NULL,

  resistencia_climatica ENUM('3 Estaciones', '4 Estaciones') NULL,

  capacidad_litros INT NULL,

  incluye_cubre_mochila BOOLEAN NULL,

  PRIMARY KEY (codigo),

  CONSTRAINT fk_equipo_excursionista

    FOREIGN KEY (rut_excursionista)

    REFERENCES excursionista(rut)

    ON UPDATE CASCADE

    ON DELETE RESTRICT

);



INSERT INTO excursionista (rut, nombre_completo, telefono, nivel_experiencia) VALUES

('12345678-5', 'Ana Pérez Soto', '987654321', 'Avanzado'),

('18765432-1', 'Carlos Muñoz Díaz', '912345678', 'Intermedio');



INSERT INTO equipo_arriendo (

  codigo, tipo, marca, dias_arriendo, garantia, estado, rut_excursionista,

  capacidad_personas, resistencia_climatica, capacidad_litros, incluye_cubre_mochila

) VALUES

('CAR-1024', 'CarpaExpedicion', 'Doite', 3, 50000, 'Reservado', '12345678-5', 4, '4 Estaciones', NULL, NULL),

('MOC-3085', 'MochilaTecnica', 'Osprey', 2, 30000, 'En uso', '12345678-5', NULL, NULL, 65, TRUE),

('CAR-2040', 'CarpaExpedicion', 'North Face', 1, 45000, 'Reservado', '18765432-1', 2, '3 Estaciones', NULL, NULL);