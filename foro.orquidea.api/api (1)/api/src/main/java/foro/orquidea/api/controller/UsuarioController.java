package foro.orquidea.api.controller;

import foro.orquidea.api.domain.usuario.DatosRegistroUsuario;
import foro.orquidea.api.domain.usuario.DatosRespuestaUsuario;
import foro.orquidea.api.domain.usuario.Usuario;
import foro.orquidea.api.domain.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<DatosRespuestaUsuario> registrar(@RequestBody @Valid DatosRegistroUsuario datos) {
        Usuario usuario = new Usuario(datos);
        usuarioRepository.save(usuario);
        return ResponseEntity.ok(new DatosRespuestaUsuario(usuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaUsuario> consultar(@PathVariable Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return ResponseEntity.ok(new DatosRespuestaUsuario(usuario));
    }

    @GetMapping
    public List<DatosRespuestaUsuario> listar() {
        return usuarioRepository.findAll().stream()
                .map(DatosRespuestaUsuario::new)
                .toList();
    }

}
