package com.ista.springboot.web.app.service;

import java.util.List;
import com.ista.springboot.web.app.entity.Profesor;

public interface IProfesorService {
    List<Profesor> findAll();
    Profesor findById(String id);
    Profesor save(Profesor profesor);
    Profesor update(String id, Profesor profesor);
    void delete(String id);

    // consultas útiles
    List<Profesor> findByDeptoId(String deptoId);
}
