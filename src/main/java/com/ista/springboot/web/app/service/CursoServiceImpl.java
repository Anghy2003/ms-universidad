package com.ista.springboot.web.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ista.springboot.web.app.entity.Curso;
import com.ista.springboot.web.app.repository.CursoRepository;
import com.ista.springboot.web.app.repository.ProfesorRepository;

@Service
public class CursoServiceImpl implements ICursoService {

    private final CursoRepository cursoRepository;
    private final ProfesorRepository profesorRepository;

    public CursoServiceImpl(CursoRepository cursoRepository, ProfesorRepository profesorRepository) {
        this.cursoRepository = cursoRepository;
        this.profesorRepository = profesorRepository;
    }

    @Override
    public List<Curso> findAll() {
        return cursoRepository.findAll();
    }

    @Override
    public Curso findById(String id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado: " + id));
    }

    @Override
    public Curso save(Curso curso) {
        // valida FK lógica
        profesorRepository.findById(curso.getProfId())
                .orElseThrow(() -> new RuntimeException("profId no existe: " + curso.getProfId()));

        curso.setId(null);
        return cursoRepository.save(curso);
    }

    @Override
    public Curso update(String id, Curso curso) {
        Curso current = findById(id);

        profesorRepository.findById(curso.getProfId())
                .orElseThrow(() -> new RuntimeException("profId no existe: " + curso.getProfId()));

        current.setProfId(curso.getProfId());
        current.setNombre(curso.getNombre());
        current.setNivel(curso.getNivel());
        current.setDescripcion(curso.getDescripcion());

        return cursoRepository.save(current);
    }

    @Override
    public void delete(String id) {
        findById(id);
        cursoRepository.deleteById(id);
    }

    @Override
    public List<Curso> findByProfId(String profId) {
        return cursoRepository.findByProfId(profId);
    }

    @Override
    public List<Curso> findByNivel(String nivel) {
        return cursoRepository.findByNivel(nivel);
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        return cursoRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
