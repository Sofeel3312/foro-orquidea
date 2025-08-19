package foro.orquidea.api.controller;

import foro.orquidea.api.domain.perfil.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/perfiles")
public class PerfilController {

    @Autowired
    private PerfilRepository perfilRepository;

    @PostMapping
    public ResponseEntity<DatosRespuestaPerfil> registrar(@RequestBody @Valid DatosRegistroPerfil datos) {
        try {
            Perfiles rol = Perfiles.valueOf(datos.rol().toUpperCase());

            if (perfilRepository.existsByRol(rol)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409: Conflicto semántico
            }

            Perfil perfil = new Perfil(rol);
            perfilRepository.save(perfil);
            return ResponseEntity.ok(new DatosRespuestaPerfil(perfil));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); // 400: Rol inválido
        }
    }

    @GetMapping("/ux")
    public ResponseEntity<List<DatosRespuestaPerfil>> listarTodosLosRoles() {
        List<DatosRespuestaPerfil> roles = Arrays.stream(Perfiles.values())
                .map(perfilEnum -> new DatosRespuestaPerfil(
                        null,
                        perfilEnum.name(),
                        perfilEnum.getEtiqueta(),
                        perfilEnum.getDescripcion()
                ))
                .toList();

        return ResponseEntity.ok(roles);
    }
}

