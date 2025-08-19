-- Migración institucional: creación de tabla 'curso'
-- Autor: Fernanda
-- Fecha: 2025-08-15
-- Contexto: Reflejo directo de la entidad Java 'Curso'

CREATE TABLE curso (
  id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'Identificador único del curso',
  nombre VARCHAR(100) NOT NULL COMMENT 'Nombre oficial del curso',
  categoria VARCHAR(50) NOT NULL COMMENT 'Categoría técnica o académica'
);

-- Inserts de prueba para validación en Insomnia
INSERT INTO curso (nombre, categoria)
VALUES
  ('Arquitectura Institucional', 'Backend'),
  ('Migraciones SQL Avanzadas', 'Base de Datos'),
  ('Diseño Semántico de Roles', 'UX');
