package com.ista.springboot.web.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ista.springboot.web.app.entity.Depto;
import com.ista.springboot.web.app.repository.DeptoRepository;

@Service
public class DeptoServiceImpl implements IDeptoService {

    private final DeptoRepository deptoRepository;

    public DeptoServiceImpl(DeptoRepository deptoRepository) {
        this.deptoRepository = deptoRepository;
    }

    @Override
    public List<Depto> findAll() {
        return deptoRepository.findAll();
    }

    @Override
    public Depto findById(String id) {
        return deptoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Depto no encontrado: " + id));
    }

    @Override
    public Depto save(Depto depto) {
        depto.setId(null); // para asegurar CREATE
        return deptoRepository.save(depto);
    }

    @Override
    public Depto update(String id, Depto depto) {
        Depto current = findById(id);
        current.setNombre(depto.getNombre());
        current.setDirector(depto.getDirector());
        current.setDescripcion(depto.getDescripcion());
        return deptoRepository.save(current);
    }

    @Override
    public void delete(String id) {
        findById(id); // valida existencia
        deptoRepository.deleteById(id);
    }
}
