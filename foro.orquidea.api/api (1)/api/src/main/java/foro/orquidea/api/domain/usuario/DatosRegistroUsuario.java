package foro.orquidea.api.domain.usuario;

public record DatosRegistroUsuario(
        String nombre,
        String correoElectronico,
        String contrasena
) {
}
