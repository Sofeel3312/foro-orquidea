package foro.orquidea.api.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DatosActualizarTopico(
        @NotNull(message = "El ID del tópico es obligatorio")
        Long id,

        @NotBlank(message = "El título no puede estar vacío")
        @Size(max = 200, message = "El título no debe exceder 200 caracteres")
        String titulo,

        @NotBlank(message = "El mensaje no puede estar vacío")
        @Size(max = 1000, message = "El mensaje no debe exceder 1000 caracteres")
        String mensaje,

        @NotNull(message = "El estado del tópico es obligatorio")
        StatusTopico status
) {
}
