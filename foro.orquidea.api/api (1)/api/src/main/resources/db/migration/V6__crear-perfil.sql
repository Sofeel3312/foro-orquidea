-- Migración institucional: creación de tabla 'perfil'
-- Autor: Fernanda
-- Fecha: 2025-08-17
-- Contexto: Control de acceso y trazabilidad UX

CREATE TABLE perfil (
  id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'Identificador único del perfil',
  nombre VARCHAR(50) NOT NULL UNIQUE COMMENT 'Nombre del perfil (ej. ADMIN, EDITOR, USUARIO)',
  descripcion VARCHAR(255) COMMENT 'Descripción del rol y sus permisos'
);
