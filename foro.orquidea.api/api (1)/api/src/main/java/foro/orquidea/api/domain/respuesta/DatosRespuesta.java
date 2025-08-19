package foro.orquidea.api.domain.respuesta;

import java.time.LocalDateTime;

public record DatosRespuesta(
        Long id,
        String contenido,
        String autor,
        LocalDateTime fechaCreacion
) {
    public DatosRespuesta(Respuesta respuesta) {
        this(
                respuesta.getId(),
                respuesta.getContenido(),
                respuesta.getAutor().getNombre(),
                respuesta.getFechaCreacion()
        );
    }
}
