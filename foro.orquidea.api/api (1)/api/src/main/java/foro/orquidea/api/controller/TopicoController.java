package foro.orquidea.api.controller;

import foro.orquidea.api.domain.respuesta.DatosRegistroRespuesta;
import foro.orquidea.api.domain.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topico")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @Autowired
    private TopicoRepository topicoRepository;

    //Registrar un nuevo topico
    @PostMapping
    public ResponseEntity <DatosListadoTopico> registrar(@RequestBody @Valid DatosRegistroTopico datos) {
        Topico topico = topicoService.registrar(datos);
        DatosListadoTopico respuesta = new DatosListadoTopico(topico);
        return ResponseEntity.ok(respuesta);
    }

    //Listar todos los topicos
    @GetMapping
    public List<DatosListadoTopico> listar() {
        return topicoRepository.findAll().stream()
                .map(DatosListadoTopico::new)
                .toList();
    }

    // Actualizar un tópico existente
    @PutMapping
    public ResponseEntity<DatosListadoTopico> actualizar(@RequestBody @Valid DatosActualizarTopico datos) {
        if (!topicoRepository.existsById(datos.id())) {
            return ResponseEntity.notFound().build();
        }
        Topico topico = topicoService.actualizar(datos);
        DatosListadoTopico respuesta = new DatosListadoTopico(topico);
        return ResponseEntity.ok(respuesta);
    }

    // Eliminar un tópico por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!topicoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        topicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Agregar una respuesta a un tópico
    @PostMapping("/{id}/respuesta")
    public ResponseEntity<Void> responder(@PathVariable Long id, @RequestBody @Valid DatosRegistroRespuesta datos) {
        topicoService.responder(id, datos);
        return ResponseEntity.ok().build();
    }
}

