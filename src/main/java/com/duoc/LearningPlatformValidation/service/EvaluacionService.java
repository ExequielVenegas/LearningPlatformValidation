package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.repository.EvaluacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionService {

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    public List<Evaluacion> obtenerTodas() {
        return evaluacionRepository.findAll();
    }

    // La guía pide también consultar evaluaciones por curso
    public List<Evaluacion> obtenerPorCurso(Long cursoId) {
        return evaluacionRepository.findByCursoId(cursoId);
    }

    public Evaluacion guardar(Evaluacion evaluacion) {
        return evaluacionRepository.save(evaluacion);
    }

    public Evaluacion actualizar(Long id, Evaluacion evaluacionActualizada) {
        return evaluacionRepository.findById(id).map(evaluacion -> {
            evaluacion.setCursoId(evaluacionActualizada.getCursoId());
            evaluacion.setNombre(evaluacionActualizada.getNombre());
            evaluacion.setPuntajeMaximo(evaluacionActualizada.getPuntajeMaximo());
            evaluacion.setFechaAplicacion(evaluacionActualizada.getFechaAplicacion());
            return evaluacionRepository.save(evaluacion);
        }).orElseThrow(() -> new RuntimeException("Evaluacion no encontrada con ID: " + id));
    }
}
