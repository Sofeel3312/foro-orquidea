package foro.orquidea.api.domain.topico;

import foro.orquidea.api.domain.curso.Curso;
import foro.orquidea.api.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloAndCursoAndAutor(
            String titulo,
            String mensaje,
            Curso curso,
            Usuario autor);

}
