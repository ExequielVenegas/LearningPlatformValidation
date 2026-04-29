package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.repository.InscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InscripcionService {

    @Autowired
    private InscripcionRepository inscripcionRepository;

    // La guía pide consultar inscripciones por curso (no todas)
    public List<Inscripcion> obtenerPorCurso(Long cursoId) {
        return inscripcionRepository.findByCursoId(cursoId);
    }

    public Inscripcion guardar(Inscripcion inscripcion) {
        return inscripcionRepository.save(inscripcion);
    }

    public void eliminar(Long id) {
        if (!inscripcionRepository.existsById(id)) {
            throw new RuntimeException("Inscripcion no encontrada con ID: " + id);
        }
        inscripcionRepository.deleteById(id);
    }
}
