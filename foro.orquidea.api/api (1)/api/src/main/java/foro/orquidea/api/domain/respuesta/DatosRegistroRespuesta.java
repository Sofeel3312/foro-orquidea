package foro.orquidea.api.domain.respuesta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DatosRegistroRespuesta(
        @NotNull(message = "El ID del autor es obligatorio")
        Long autorId,

        @NotNull(message = "El ID del tópico es obligatorio")
        Long topicoId,

        @NotBlank(message = "El contenido de la respuesta no puede estar vacío")
        @Size(max = 1000, message = "La respuesta no debe exceder 1000 caracteres")
        String contenido
) {}
