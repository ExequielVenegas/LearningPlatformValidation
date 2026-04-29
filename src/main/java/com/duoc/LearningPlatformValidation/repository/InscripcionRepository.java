package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    // Busca todas las inscripciones de un curso específico
    // La guía pide: GET /api/inscripciones/curso/{cursoID}
    List<Inscripcion> findByCursoId(Long cursoId);
}
