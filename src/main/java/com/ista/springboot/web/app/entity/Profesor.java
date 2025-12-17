package com.ista.springboot.web.app.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Document(collection = "profesores")
public class Profesor {

    @Id
    private String id;

    // FK lógica hacia Depto
    @NotBlank(message = "deptoId es obligatorio")
    private String deptoId;

    @NotBlank(message = "Nombre es obligatorio")
    @Size(min = 3, max = 60, message = "Nombre debe tener entre 3 y 60 caracteres")
    private String nombre;

    @NotBlank(message = "Dirección es obligatoria")
    @Size(min = 5, max = 120, message = "Dirección debe tener entre 5 y 120 caracteres")
    private String direccion;

    @NotBlank(message = "Teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{7,10}$", message = "Teléfono debe tener 7 a 10 dígitos")
    private String telefono;

    public Profesor() {}

    public Profesor(String deptoId, String nombre, String direccion, String telefono) {
        this.deptoId = deptoId;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDeptoId() { return deptoId; }
    public void setDeptoId(String deptoId) { this.deptoId = deptoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
