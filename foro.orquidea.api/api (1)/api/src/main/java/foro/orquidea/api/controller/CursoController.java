package foro.orquidea.api.controller;

import foro.orquidea.api.domain.curso.Curso;
import foro.orquidea.api.domain.curso.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curso")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @PostMapping
    public Curso registrar(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }
}
