package com.ista.springboot.web.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ista.springboot.web.app.entity.Profesor;
import com.ista.springboot.web.app.repository.DeptoRepository;
import com.ista.springboot.web.app.repository.ProfesorRepository;

@Service
public class ProfesorServiceImpl implements IProfesorService {

    private final ProfesorRepository profesorRepository;
    private final DeptoRepository deptoRepository;

    public ProfesorServiceImpl(ProfesorRepository profesorRepository, DeptoRepository deptoRepository) {
        this.profesorRepository = profesorRepository;
        this.deptoRepository = deptoRepository;
    }

    @Override
    public List<Profesor> findAll() {
        return profesorRepository.findAll();
    }

    @Override
    public Profesor findById(String id) {
        return profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado: " + id));
    }

    @Override
    public Profesor save(Profesor profesor) {
        // valida FK lógica
        deptoRepository.findById(profesor.getDeptoId())
                .orElseThrow(() -> new RuntimeException("deptoId no existe: " + profesor.getDeptoId()));

        profesor.setId(null);
        return profesorRepository.save(profesor);
    }

    @Override
    public Profesor update(String id, Profesor profesor) {
        Profesor current = findById(id);

        deptoRepository.findById(profesor.getDeptoId())
                .orElseThrow(() -> new RuntimeException("deptoId no existe: " + profesor.getDeptoId()));

        current.setDeptoId(profesor.getDeptoId());
        current.setNombre(profesor.getNombre());
        current.setDireccion(profesor.getDireccion());
        current.setTelefono(profesor.getTelefono());

        return profesorRepository.save(current);
    }

    @Override
    public void delete(String id) {
        findById(id);
        profesorRepository.deleteById(id);
    }

    @Override
    public List<Profesor> findByDeptoId(String deptoId) {
        return profesorRepository.findByDeptoId(deptoId);
    }
}
