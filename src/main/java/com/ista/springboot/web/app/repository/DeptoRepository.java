package com.ista.springboot.web.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.ista.springboot.web.app.entity.Depto;

public interface DeptoRepository extends MongoRepository<Depto, String> {
    // CRUD básico heredado
}
