package foro.orquidea.api.domain.topico;

import foro.orquidea.api.domain.curso.Curso;
import foro.orquidea.api.domain.respuesta.Respuesta;
import foro.orquidea.api.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String mensaje;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusTopico status = StatusTopico.NO_RESPONDIDO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false)
    private Usuario autor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    public Topico(DatosRegistroTopico datos, Usuario autor, Curso curso) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaCreacion = LocalDateTime.now();
        this.status = datos.status(); // Usa el status enviado en el DTO
        this.autor = autor;
        this.curso = curso;
    }

    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Respuesta> respuesta = new ArrayList<>();
    public List<Respuesta> getRespuestas() {
        return respuesta;
    }
    public void agregarRespuesta(Respuesta respuesta) {
        this.respuesta.add(respuesta);
        respuesta.setTopico(this); // Refuerza la bidireccionalidad
    }
    public void marcarComoRespondido() {
        this.status = StatusTopico.RESPONDIDO;
    }

}