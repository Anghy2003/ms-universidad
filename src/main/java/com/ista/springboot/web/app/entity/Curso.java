package com.ista.springboot.web.app.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "cursos")
public class Curso {

    @Id
    private String id;

    // FK lógica hacia Profesor
    @NotBlank(message = "profId es obligatorio")
    private String profId;

    @NotBlank(message = "Nombre es obligatorio")
    @Size(min = 3, max = 80, message = "Nombre debe tener entre 3 y 80 caracteres")
    private String nombre;

    @NotBlank(message = "Nivel es obligatorio")
    @Size(min = 1, max = 30, message = "Nivel debe tener entre 1 y 30 caracteres")
    private String nivel;

    @Size(max = 200, message = "Descripción máximo 200 caracteres")
    private String descripcion;

    public Curso() {}

    public Curso(String profId, String nombre, String nivel, String descripcion) {
        this.profId = profId;
        this.nombre = nombre;
        this.nivel = nivel;
        this.descripcion = descripcion;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProfId() { return profId; }
    public void setProfId(String profId) { this.profId = profId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
