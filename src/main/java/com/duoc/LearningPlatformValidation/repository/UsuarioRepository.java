package com.duoc.LearningPlatformValidation.repository;

import com.duoc.LearningPlatformValidation.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository marca esta interfaz como componente de acceso a datos
// JpaRepository<Usuario, Long> nos da CRUD gratis:
// - save(), findById(), findAll(), deleteById(), etc.
// El Long es el tipo del ID de la entidad Usuario
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Spring genera el SQL automáticamente basándose en el nombre del método
    // findByCorreo → SELECT * FROM USUARIOS WHERE CORREO = ?
    Usuario findByCorreo(String correo);
}
