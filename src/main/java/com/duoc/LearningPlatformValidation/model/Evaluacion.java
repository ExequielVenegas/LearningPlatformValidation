package com.duoc.LearningPlatformValidation.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "EVALUACIONES")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CURSO_ID", nullable = false)
    private Long cursoId;

    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @Column(name = "PUNTAJE_MAXIMO", nullable = false)
    private int puntajeMaximo;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_APLICACION", nullable = false)
    private Date fechaAplicacion;

    public Evaluacion() {}

    public Evaluacion(Long cursoId, String nombre, int puntajeMaximo, Date fechaAplicacion) {
        this.cursoId = cursoId;
        this.nombre = nombre;
        this.puntajeMaximo = puntajeMaximo;
        this.fechaAplicacion = fechaAplicacion;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getPuntajeMaximo() { return puntajeMaximo; }
    public void setPuntajeMaximo(int puntajeMaximo) { this.puntajeMaximo = puntajeMaximo; }

    public Date getFechaAplicacion() { return fechaAplicacion; }
    public void setFechaAplicacion(Date fechaAplicacion) { this.fechaAplicacion = fechaAplicacion; }
}
