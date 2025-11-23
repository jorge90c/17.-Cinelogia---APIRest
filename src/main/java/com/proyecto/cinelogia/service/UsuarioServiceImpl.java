package com.proyecto.cinelogia.service;
import com.proyecto.cinelogia.dao.UsuarioDao;
import com.proyecto.cinelogia.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioDao usuarioDao;

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioDao.listarUsuarios();
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioDao.buscarPorId(id);
    }

    @Override
    public Usuario buscarPorUsername(String username) {
        return usuarioDao.buscarPorUsername(username);
    }

    @Override
    public Usuario actualizarUsuario(Usuario usuario){
        return usuarioDao.actualizarUsuario(usuario);
    } 

    /*@Override
    public Usuario actualizarUsuarioPorId(Long id, Usuario usuario){
        return usuarioDao.actualizarUsuarioPorId(id,usuario);
    }*/

    @Override
    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioDao.guardarUsuario(usuario);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        return usuarioDao.eliminarPorId(id);
    }

    // Método auxiliar para login
    public boolean validarCredenciales(String username, String password) {
        Usuario usuario = buscarPorUsername(username);
        return usuario != null && usuario.getPassword().equals(password);
    }

    @Override
    public Usuario actualizarRol(Long usuarioId, Long rolId) {
        return usuarioDao.actualizarRol(usuarioId, rolId);
    }
}

