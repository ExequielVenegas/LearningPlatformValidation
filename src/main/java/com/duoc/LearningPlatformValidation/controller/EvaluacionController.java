package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.service.EvaluacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    @Autowired
    private EvaluacionService evaluacionService;

    // GET /api/evaluaciones
    @GetMapping
    public ResponseEntity<List<Evaluacion>> obtenerTodas() {
        return ResponseEntity.ok(evaluacionService.obtenerTodas());
    }

    // GET /api/evaluaciones/curso/{cursoId}
    // La guía pide consultar evaluaciones por curso
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Evaluacion>> obtenerPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(evaluacionService.obtenerPorCurso(cursoId));
    }

    // POST /api/evaluaciones
    @PostMapping
    public ResponseEntity<Evaluacion> crear(@RequestBody Evaluacion evaluacion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluacionService.guardar(evaluacion));
    }

    // PUT /api/evaluaciones/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Evaluacion> actualizar(@PathVariable Long id, @RequestBody Evaluacion evaluacion) {
        try {
            return ResponseEntity.ok(evaluacionService.actualizar(id, evaluacion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
