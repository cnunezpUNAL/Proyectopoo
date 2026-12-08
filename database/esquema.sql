-- Esquema de la base de datos del proyecto.
-- Ejecutar UNA vez (en phpMyAdmin > pestaña SQL, o en MySQL Workbench) antes de correr la app.

CREATE DATABASE IF NOT EXISTS proyectopoo;
USE proyectopoo;

-- Un usuario del sistema de login
CREATE TABLE IF NOT EXISTS usuarios (
    id              INT AUTO_INCREMENT,
    nombre_usuario  VARCHAR(50) NOT NULL UNIQUE,
    contrasena_hash VARCHAR(64) NOT NULL,          -- SHA-256 en hexadecimal (64 caracteres)
    fecha_registro  DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);

-- Cada consulta de un ticker que hace un usuario.
-- Relacion: un usuario tiene muchas consultas (llave foranea usuario_id).
CREATE TABLE IF NOT EXISTS consultas (
    id              INT AUTO_INCREMENT,
    usuario_id      INT NOT NULL,
    ticker          VARCHAR(20) NOT NULL,
    fecha_inicio    DATE,
    fecha_fin       DATE,
    intervalo       VARCHAR(20),
    fecha_consulta  DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);
