package foro.orquidea.api.domain.perfil;

public record DatosRespuestaPerfil(
        Long id,
        String rol,
        String etiqueta,
        String descripcion
) {
    public DatosRespuestaPerfil(Perfil perfil) {
        this(
                perfil.getId(),
                perfil.getRol().name(),
                perfil.getRol().getEtiqueta(),
                perfil.getRol().getDescripcion());
    }
}
