package foro.orquidea.api.domain.respuesta;

import foro.orquidea.api.domain.topico.StatusTopico;
import foro.orquidea.api.domain.topico.Topico;
import foro.orquidea.api.domain.topico.TopicoRepository;
import foro.orquidea.api.domain.usuario.Usuario;
import foro.orquidea.api.domain.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RespuestaService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    public DatosRespuesta registrar(DatosRegistroRespuesta datos) {
        Topico topico = topicoRepository.findById(datos.topicoId())
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));

        Usuario autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new EntityNotFoundException("Autor no encontrado"));

        if (!topico.getStatus().equals(StatusTopico.NO_RESPONDIDO)) {
            throw new IllegalStateException("El tópico ya fue respondido");
        }

        if (respuestaRepository.existsByTopicoIdAndAutorId(datos.topicoId(), datos.autorId())) {
            throw new IllegalStateException("Este autor ya respondió este tópico");
        }

        Respuesta respuesta = new Respuesta(datos, topico, autor);
        respuestaRepository.save(respuesta);

        topico.marcarComoRespondido();
        topicoRepository.save(topico);

        return new DatosRespuesta(respuesta);
    }

}
