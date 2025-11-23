package com.proyecto.cinelogia.dao;
import com.proyecto.cinelogia.model.Usuario;
import java.util.List;

public interface UsuarioDao {

    List<Usuario> listarUsuarios();

    Usuario buscarPorId(Long id);

    Usuario buscarPorUsername(String username);

    Usuario actualizarUsuario(Usuario usuario);

    /*Usuario actualizarUsuarioPorId(Long id, Usuario usuario);*/

    Usuario guardarUsuario(Usuario usuario);

    boolean eliminarPorId(Long id);

    Usuario actualizarRol(Long usuarioId, Long rolId);
}

