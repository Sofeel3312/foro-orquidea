-- ========================================
-- Script institucional: Creación de tabla PERFIL
-- Autor: Fernanda
-- Propósito: Definir perfiles con trazabilidad semántica
-- ========================================

CREATE TABLE perfil (
    id INT PRIMARY KEY AUTO_INCREMENT 'Identificador único del perfil',
    nombre VARCHAR(50) NOT NULL UNIQUE 'Nombre del perfil (ej. ADMIN, MODERADOR)'

);
