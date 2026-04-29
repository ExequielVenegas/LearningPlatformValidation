package com.duoc.LearningPlatformValidation.model;

import jakarta.persistence.*;

// @Entity le dice a Spring que esta clase representa una tabla en la base de datos
@Entity
// @Table indica el nombre exacto de la tabla en Oracle
@Table(name = "USUARIOS")
public class Usuario {

    // @Id indica que este campo es la clave primaria (identificador único)
    @Id
    // @GeneratedValue hace que el ID se genere automáticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "CORREO", nullable = false, unique = true)
    private String correo;

    @Column(name = "CONTRASENA", nullable = false)
    private String contrasena;

    // El rol puede ser "estudiante" o "profesor"
    @Column(name = "ROL", nullable = false)
    private String rol;

    // Constructor vacío requerido por JPA
    public Usuario() {}

    public Usuario(String nombre, String correo, String contrasena, String rol) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
