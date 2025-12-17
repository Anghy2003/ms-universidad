package com.ista.springboot.web.app.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "deptos")
public class Depto {

    @Id
    private String id;

    @NotBlank(message = "Nombre es obligatorio")
    @Size(min = 3, max = 60, message = "Nombre debe tener entre 3 y 60 caracteres")
    private String nombre;

    @NotBlank(message = "Director es obligatorio")
    @Size(min = 3, max = 60, message = "Director debe tener entre 3 y 60 caracteres")
    private String director;

    @Size(max = 200, message = "Descripción máximo 200 caracteres")
    private String descripcion;

    public Depto() {}

    public Depto(String nombre, String director, String descripcion) {
        this.nombre = nombre;
        this.director = director;
        this.descripcion = descripcion;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
