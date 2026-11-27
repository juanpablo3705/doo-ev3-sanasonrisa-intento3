CREATE DATABASE IF NOT EXISTS clinica_dental_fx;
USE clinica_dental_fx;

CREATE TABLE IF NOT EXISTS ortodoncia (
    id INT PRIMARY KEY AUTO_INCREMENT,
    descripcion VARCHAR(100) NOT NULL UNIQUE,
    sesiones INT NOT NULL,
    duracion INT NOT NULL,
    tipo_brackets VARCHAR(50) NOT NULL,
    plan_dental_previo BOOLEAN NOT NULL,
    financiamiento_activo BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS implante (
    id INT PRIMARY KEY AUTO_INCREMENT,
    descripcion VARCHAR(100) NOT NULL UNIQUE,
    sesiones INT NOT NULL,
    duracion INT NOT NULL,
    corona_porcelana BOOLEAN NOT NULL
);

INSERT INTO ortodoncia (descripcion, sesiones, duracion, tipo_brackets, plan_dental_previo, financiamiento_activo)
SELECT 'Ortodoncia metálica superior', 12, 45, 'Metálicos', FALSE, TRUE
WHERE NOT EXISTS (SELECT 1 FROM ortodoncia WHERE descripcion = 'Ortodoncia metálica superior');

INSERT INTO ortodoncia (descripcion, sesiones, duracion, tipo_brackets, plan_dental_previo, financiamiento_activo)
SELECT 'Ortodoncia estética inferior', 10, 40, 'Estéticos', TRUE, FALSE
WHERE NOT EXISTS (SELECT 1 FROM ortodoncia WHERE descripcion = 'Ortodoncia estética inferior');

INSERT INTO implante (descripcion, sesiones, duracion, corona_porcelana)
SELECT 'Implante unitario incisivo', 2, 75, FALSE
WHERE NOT EXISTS (SELECT 1 FROM implante WHERE descripcion = 'Implante unitario incisivo');

INSERT INTO implante (descripcion, sesiones, duracion, corona_porcelana)
SELECT 'Implante molar con corona', 3, 90, TRUE
WHERE NOT EXISTS (SELECT 1 FROM implante WHERE descripcion = 'Implante molar con corona');
