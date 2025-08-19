-- Migración institucional: creación de tabla 'usuario'
-- Autor: Fernanda
-- Fecha: 2025-08-15
-- Contexto: Base para trazabilidad de tópicos y respuestas

CREATE TABLE usuario (
  id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'Identificador único del usuario',
  nombre VARCHAR(100) NOT NULL COMMENT 'Nombre completo del usuario',
  correo_electronico VARCHAR(100) NOT NULL UNIQUE COMMENT 'Correo institucional del usuario',
  contrasena VARCHAR(100) NOT NULL COMMENT 'Hash de la contraseña'
);
