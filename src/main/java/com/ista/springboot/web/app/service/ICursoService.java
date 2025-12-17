package com.ista.springboot.web.app.service;

import java.util.List;
import com.ista.springboot.web.app.entity.Curso;

public interface ICursoService {
    List<Curso> findAll();
    Curso findById(String id);
    Curso save(Curso curso);
    Curso update(String id, Curso curso);
    void delete(String id);

    // consultas útiles
    List<Curso> findByProfId(String profId);
    List<Curso> findByNivel(String nivel);
    List<Curso> findByNombre(String nombre);
}
