package foro.orquidea.api.domain.topico;

import java.time.LocalDateTime;

public record DatosListadoTopico(
        Long id,
        String titulo,
        String mensaje,
        StatusTopico status,
        String curso,
        String autor,
        LocalDateTime fechaCreacion
) {
    public DatosListadoTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getStatus(),
                topico.getCurso().getNombre(),
                topico.getAutor().getNombre(),
                topico.getFechaCreacion()
        );
    }
}

