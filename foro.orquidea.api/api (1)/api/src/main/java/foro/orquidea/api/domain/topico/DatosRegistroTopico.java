package foro.orquidea.api.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosRegistroTopico(
        Long id,
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotNull StatusTopico status,
        @NotNull Long autorId,
        @NotNull Long cursoId
) {}
