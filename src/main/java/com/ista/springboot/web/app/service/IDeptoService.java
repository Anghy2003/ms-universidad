package com.ista.springboot.web.app.service;

import java.util.List;
import com.ista.springboot.web.app.entity.Depto;

public interface IDeptoService {
    List<Depto> findAll();
    Depto findById(String id);
    Depto save(Depto depto);      // Create
    Depto update(String id, Depto depto); // Update
    void delete(String id);       // Delete
}
