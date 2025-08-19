CREATE TABLE respuesta (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    contenido TEXT NOT NULL,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    autor_id BIGINT NOT NULL,
    topico_id BIGINT NOT NULL,

    CONSTRAINT fk_respuesta_autor FOREIGN KEY (autor_id) REFERENCES usuario(id),
    CONSTRAINT fk_respuesta_topico FOREIGN KEY (topico_id) REFERENCES topico(id),
    CONSTRAINT uq_respuesta_unica_por_autor_topico UNIQUE (autor_id, topico_id)
);
