package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service marca esta clase como la capa de lógica de negocio
// Aquí va toda la lógica antes de tocar la base de datos
@Service
public class UsuarioService {

    // @Autowired le dice a Spring que inyecte automáticamente el repositorio
    // Esto es la "inyección de dependencias" que pide la pauta
    @Autowired
    private UsuarioRepository usuarioRepository;

    // Retorna todos los usuarios
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    // Busca un usuario por su ID
    // Optional significa que puede venir vacío si no existe
    public Optional<Usuario> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    // Guarda un nuevo usuario en la base de datos
    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // Actualiza un usuario existente
    // Primero verifica que exista, luego actualiza sus campos
    public Usuario actualizar(Long id, Usuario usuarioActualizado) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(usuarioActualizado.getNombre());
            usuario.setCorreo(usuarioActualizado.getCorreo());
            usuario.setContrasena(usuarioActualizado.getContrasena());
            usuario.setRol(usuarioActualizado.getRol());
            return usuarioRepository.save(usuario);
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    // Elimina un usuario por su ID
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }
}
