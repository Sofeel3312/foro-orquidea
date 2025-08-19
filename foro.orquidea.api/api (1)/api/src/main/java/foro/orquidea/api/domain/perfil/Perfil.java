package foro.orquidea.api.domain.perfil;

import jakarta.persistence.*;

@Entity
@Table(name = "perfil")
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol", unique = true, nullable = false)
    private Perfiles rol;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    public Perfil() {}

    public Perfil(Perfiles rol) {
        this.rol = rol;
        this.descripcion = rol.getDescripcion();
    }

    public Long getId() {
        return id;
    }

    public Perfiles getRol() {
        return rol;
    }

    public void setRol(Perfiles rol) {
        this.rol = rol;
        this.descripcion = rol.getDescripcion(); // Refuerza trazabilidad
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEtiqueta() {
        return rol.getEtiqueta();
    }
}
