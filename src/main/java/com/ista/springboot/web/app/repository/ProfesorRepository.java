package com.ista.springboot.web.app.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ista.springboot.web.app.entity.Profesor;

public interface ProfesorRepository extends MongoRepository<Profesor, String> {

    // Profesores por Departamento (DEPTO 1 -> M PROFESOR)
    List<Profesor> findByDeptoId(String deptoId);

    // (opcional pero útil) Buscar por nombre
    List<Profesor> findByNombreContainingIgnoreCase(String nombre);
}
