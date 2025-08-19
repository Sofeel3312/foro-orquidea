package foro.orquidea.api.domain.topico;

import foro.orquidea.api.domain.curso.Curso;
import foro.orquidea.api.domain.curso.CursoRepository;
import foro.orquidea.api.domain.respuesta.DatosRegistroRespuesta;
import foro.orquidea.api.domain.respuesta.Respuesta;
import foro.orquidea.api.domain.respuesta.RespuestaRepository;
import foro.orquidea.api.domain.usuario.Usuario;
import foro.orquidea.api.domain.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TopicoService {
    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private RespuestaRepository respuestaRepository;

    public Topico registrar(DatosRegistroTopico datos) {
        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso no encontrado"));

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new EntityNotFoundException("Autor no encontrado"));

        if (topicoRepository.existsByTituloAndCursoAndAutor(
                datos.titulo(), datos.mensaje(), curso, autor)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tópico duplicado");
        }

        Topico topico = new Topico(datos, autor, curso);

        return topicoRepository.save(topico);
    }
    public void responder(Long topicoId, DatosRegistroRespuesta datos) {
        Topico topico = topicoRepository.findById(topicoId)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        Respuesta respuesta = new Respuesta();
        respuesta.setContenido(datos.contenido().trim());
        respuesta.setAutor(autor);
        respuesta.setTopico(topico);

        respuestaRepository.save(respuesta);
        topico.agregarRespuesta(respuesta);
        topicoRepository.save(topico);
    }
    public Topico actualizar(DatosActualizarTopico datos) {
        Topico topico = topicoRepository.findById(datos.id())
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));

        // Validación semántica: evitar duplicados
        boolean duplicado = topicoRepository.existsByTituloAndCursoAndAutor(
                datos.titulo(), datos.mensaje(), topico.getCurso(), topico.getAutor());

        if (duplicado && !topico.getTitulo().equals(datos.titulo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tópico duplicado");
        }

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setStatus(datos.status());

        return topicoRepository.save(topico);
    }
    @Transactional
    public void eliminar(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));

        topico.getRespuestas().clear(); // Prevención explícita si no usas orphanRemoval
        topicoRepository.delete(topico);
    }
}
