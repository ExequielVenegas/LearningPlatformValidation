package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    // Busca todos los cursos que pertenecen a un profesor específico
    List<Curso> findByProfesorId(Long profesorId);
}
