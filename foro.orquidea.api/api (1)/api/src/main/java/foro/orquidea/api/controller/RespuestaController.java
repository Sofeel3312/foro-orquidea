package foro.orquidea.api.controller;

import foro.orquidea.api.domain.respuesta.DatosRegistroRespuesta;
import foro.orquidea.api.domain.respuesta.DatosRespuesta;
import foro.orquidea.api.domain.respuesta.RespuestaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    @Autowired
    private RespuestaService respuestaService;

    @PostMapping
    public ResponseEntity<DatosRespuesta> registrar(@RequestBody @Valid DatosRegistroRespuesta datos) {
        DatosRespuesta respuesta = respuestaService.registrar(datos);
        return ResponseEntity.ok(respuesta);
    }
}
