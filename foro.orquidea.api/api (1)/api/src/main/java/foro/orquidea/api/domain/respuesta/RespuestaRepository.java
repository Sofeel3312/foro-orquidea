package foro.orquidea.api.domain.respuesta;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
    List<Respuesta> findByTopicoId(Long topicoId);

    boolean existsByTopicoIdAndAutorId(Long topicoId, Long autorId);

    long countByTopicoId(Long topicoId);
}
