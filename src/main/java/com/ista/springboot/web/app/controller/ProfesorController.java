package com.ista.springboot.web.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ista.springboot.web.app.entity.Profesor;
import com.ista.springboot.web.app.service.IProfesorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/profesores")
@CrossOrigin(origins = "*")
public class ProfesorController {

    private final IProfesorService profesorService;

    public ProfesorController(IProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    // GET: listar todos
    @GetMapping
    public List<Profesor> listar() {
        return profesorService.findAll();
    }

    // GET: buscar por id
    @GetMapping("/{id}")
    public Profesor obtener(@PathVariable String id) {
        return profesorService.findById(id);
    }

    // GET: listar por depto
    @GetMapping("/by-depto/{deptoId}")
    public List<Profesor> listarPorDepto(@PathVariable String deptoId) {
        return profesorService.findByDeptoId(deptoId);
    }

    // POST: crear
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Profesor crear(@Valid @RequestBody Profesor profesor) {
        return profesorService.save(profesor);
    }

    // PUT: actualizar
    @PutMapping("/{id}")
    public Profesor actualizar(@PathVariable String id, @Valid @RequestBody Profesor profesor) {
        return profesorService.update(id, profesor);
    }

    // DELETE: eliminar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        profesorService.delete(id);
    }
}
