CREATE TABLE topico (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'Identificador único del tópico',
    titulo VARCHAR(100) NOT NULL COMMENT 'Título del tópico',
    mensaje TEXT NOT NULL COMMENT 'Mensaje del foro',
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de creación',
    status VARCHAR(30) NOT NULL DEFAULT 'NO_RESPONDIDO' COMMENT 'Estado del topico',
    autor_id BIGINT NOT NULL COMMENT 'Usuario que creó el tópico',
    curso_id BIGINT NOT NULL COMMENT 'Curso asociado al tópico',

    CONSTRAINT fk_topico_autor FOREIGN KEY (autor_id) REFERENCES usuario(id),
    CONSTRAINT fk_topico_curso FOREIGN KEY (curso_id) REFERENCES curso(id),
    CONSTRAINT uq_topico_unico_por_autor_curso UNIQUE (titulo, mensaje, autor_id, curso_id)
);
