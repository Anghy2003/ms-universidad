package com.ista.springboot.web.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ista.springboot.web.app.entity.Depto;
import com.ista.springboot.web.app.service.IDeptoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/deptos")
@CrossOrigin(origins = "*")
public class DeptoController {

    private final IDeptoService deptoService;

    public DeptoController(IDeptoService deptoService) {
        this.deptoService = deptoService;
    }

    // GET: listar todos
    @GetMapping
    public List<Depto> listar() {
        return deptoService.findAll();
    }

    // GET: buscar por id
    @GetMapping("/{id}")
    public Depto obtener(@PathVariable String id) {
        return deptoService.findById(id);
    }

    // POST: crear
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Depto crear(@Valid @RequestBody Depto depto) {
        return deptoService.save(depto);
    }

    // PUT: actualizar
    @PutMapping("/{id}")
    public Depto actualizar(@PathVariable String id, @Valid @RequestBody Depto depto) {
        return deptoService.update(id, depto);
    }

    // DELETE: eliminar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        deptoService.delete(id);
    }
}
