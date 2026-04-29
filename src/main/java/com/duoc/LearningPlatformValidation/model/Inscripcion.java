package com.duoc.LearningPlatformValidation.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "INSCRIPCIONES")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CURSO_ID", nullable = false)
    private Long cursoId;

    @Column(name = "ESTUDIANTE_ID", nullable = false)
    private Long estudianteId;

    // @Temporal indica que es una fecha (sin hora)
    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_INSCRIPCION", nullable = false)
    private Date fechaInscripcion;

    public Inscripcion() {}

    public Inscripcion(Long cursoId, Long estudianteId, Date fechaInscripcion) {
        this.cursoId = cursoId;
        this.estudianteId = estudianteId;
        this.fechaInscripcion = fechaInscripcion;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public Long getEstudianteId() { return estudianteId; }
    public void setEstudianteId(Long estudianteId) { this.estudianteId = estudianteId; }

    public Date getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(Date fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }
}
