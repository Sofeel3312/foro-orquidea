-- ========================================
-- Script institucional: Relación USUARIO - PERFIL
-- Autor: Fernanda
-- Propósito: Control de acceso mediante asignación de perfiles
-- ========================================

CREATE TABLE usuario_perfil (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'Identificador único de la relación',
    usuario_id BIGINT NOT NULL COMMENT 'Referencia al usuario',
    perfil_id BIGINT NOT NULL COMMENT 'Referencia al perfil asignado',

    CONSTRAINT fk_usuario FOREIGN KEY (usuario_id)
        REFERENCES usuario(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_perfil FOREIGN KEY (perfil_id)
        REFERENCES perfil(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

