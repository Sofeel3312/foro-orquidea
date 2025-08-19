package foro.orquidea.api.domain.perfil;

public enum Perfiles {
    ADMIN("Administrador", "Acceso total"),
    EDITOR("Editor", "Gestión de contenidos"),
    USUARIO("Usuario", "Visualización");

    private final String etiqueta;
    private final String descripcion;

    Perfiles(String etiqueta, String descripcion) {
        this.etiqueta = etiqueta;
        this.descripcion = descripcion;
    }

    public String getEtiqueta() {
        return etiqueta; }

    public String getDescripcion() {
        return descripcion; }
}

