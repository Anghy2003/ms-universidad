package com.ista.springboot.web.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ista.springboot.web.app.entity.Curso;
import com.ista.springboot.web.app.service.ICursoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

    private final ICursoService cursoService;

    public CursoController(ICursoService cursoService) {
        this.cursoService = cursoService;
    }

    // GET: listar todos
    @GetMapping
    public List<Curso> listar() {
        return cursoService.findAll();
    }

    // GET: buscar por id
    @GetMapping("/{id}")
    public Curso obtener(@PathVariable String id) {
        return cursoService.findById(id);
    }

    // GET: listar por profesor
    @GetMapping("/by-prof/{profId}")
    public List<Curso> listarPorProfesor(@PathVariable String profId) {
        return cursoService.findByProfId(profId);
    }

    // GET: filtrar por nivel (opcional)
    @GetMapping("/by-nivel/{nivel}")
    public List<Curso> listarPorNivel(@PathVariable String nivel) {
        return cursoService.findByNivel(nivel);
    }

    // GET: buscar por nombre (opcional)
    @GetMapping("/buscar")
    public List<Curso> buscarPorNombre(@RequestParam String q) {
        return cursoService.findByNombre(q);
    }

    // POST: crear
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Curso crear(@Valid @RequestBody Curso curso) {
        return cursoService.save(curso);
    }

    // PUT: actualizar
    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable String id, @Valid @RequestBody Curso curso) {
        return cursoService.update(id, curso);
    }

    // DELETE: eliminar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        cursoService.delete(id);
    }
}
