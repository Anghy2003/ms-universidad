package com.ista.springboot.web.app.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ista.springboot.web.app.entity.Curso;

public interface CursoRepository extends MongoRepository<Curso, String> {

    // Cursos por profesor (PROFESOR 1 -> M CURSO)
    List<Curso> findByProfId(String profId);

    // Buscar por nivel (Ej: "Básico", "Intermedio", "Avanzado")
    List<Curso> findByNivel(String nivel);

    // Buscar por nombre (contiene, sin importar mayúsc/minúsc)
    List<Curso> findByNombreContainingIgnoreCase(String nombre);
}
