package com.proyecto.cinelogia.service;

import com.proyecto.cinelogia.model.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listarUsuarios();
    Usuario buscarPorId(Long id);
    Usuario buscarPorUsername(String username);
    Usuario actualizarUsuario(Usuario usuario);
    // actualizarUsuarioPorId(Long id, Usuario usuario);
    Usuario guardarUsuario(Usuario usuario);
    boolean eliminarPorId(Long id);
    boolean validarCredenciales(String username, String password);
    Usuario actualizarRol(Long usuarioId, Long rolId);
}

