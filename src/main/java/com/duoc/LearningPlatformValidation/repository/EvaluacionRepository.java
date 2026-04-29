package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    // Busca todas las evaluaciones de un curso específico
    // La guía pide: GET /api/evaluaciones/curso/{cursoID}
    List<Evaluacion> findByCursoId(Long cursoId);
}
