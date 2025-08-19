package foro.orquidea.api.controller;

import foro.orquidea.api.domain.perfil.Perfil;
import foro.orquidea.api.domain.perfil.PerfilRepository;
import foro.orquidea.api.domain.usuario.Usuario;
import foro.orquidea.api.domain.usuario.UsuarioRepository;
import foro.orquidea.api.domain.usuarioperfil.DatosAsignacionPerfil;
import foro.orquidea.api.domain.usuarioperfil.UsuarioPerfil;
import foro.orquidea.api.domain.usuarioperfil.UsuarioPerfilRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/usuario-perfil")
public class UsuarioPerfilController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PerfilRepository perfilRepository;

    @Autowired
    private UsuarioPerfilRepository usuarioPerfilRepository;

    @PostMapping
    public ResponseEntity<?> asignarPerfil(@RequestBody @Valid DatosAsignacionPerfil datos) {
        Usuario usuario = usuarioRepository.findById(datos.usuarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Perfil perfil = perfilRepository.findById(datos.perfilId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfil no encontrado"));

        if (usuarioPerfilRepository.existsByUsuarioAndPerfil(usuario, perfil)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409: Ya asignado
        }

        UsuarioPerfil relacion = new UsuarioPerfil(usuario, perfil);
        usuarioPerfilRepository.save(relacion);

        return ResponseEntity.ok().build();
    }
}

