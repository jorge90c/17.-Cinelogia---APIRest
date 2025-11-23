package com.proyecto.cinelogia.dao;
import com.proyecto.cinelogia.model.Rol;
import com.proyecto.cinelogia.model.Usuario;
import com.proyecto.cinelogia.repository.RolRepository;
import com.proyecto.cinelogia.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UsuarioDaoImpl implements UsuarioDao {

    @Autowired 
    UsuarioRepository usuarioRepository;

    @Autowired 
    RolRepository rolRepository;

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    @Override
    public Usuario actualizarUsuario(Usuario usuario){
        Usuario usuarioExistente = usuarioRepository.findById(usuario.getId()).orElse(null);
        if (usuarioExistente != null) {
            usuarioExistente.setUsername(usuario.getUsername());
            usuarioExistente.setPassword(usuario.getPassword());
            usuarioExistente.setRol(usuario.getRol());
            usuarioExistente.setCorreo(usuario.getCorreo());
            usuarioExistente.setNombre(usuario.getNombre());
            usuarioExistente.setApellido(usuario.getApellido());
            // Actualiza todos los campos
            return usuarioRepository.save(usuarioExistente);
        }
        return null;
    }

    /*@Override
    public Usuario actualizarUsuarioPorId(Long id, Usuario usuario){
        Usuario usuarioExistente = usuarioRepository.findById(id).orElse(null);
        if (usuarioExistente != null) {
            if (usuario.getUsername()!= null) {
                usuarioExistente.setUsername(usuario.getUsername());                
            }
            if (usuario.getPassword()!=null) {
                usuarioExistente.setPassword(usuario.getPassword());
            }
            if (usuario.getRol()!=null) {
                usuarioExistente.setRol(usuario.getRol());
            }
            // Actualiza solo los que no son nulos
            return usuarioRepository.save(usuarioExistente);
        }
        return null;
    }*/

    @Override
    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        usuarioRepository.deleteById(id);
        return !usuarioRepository.existsById(id);
    }


    @Override
    public Usuario actualizarRol(Long usuarioId, Long rolId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        usuario.setRol(rol);
        return usuarioRepository.save(usuario);
    }
}
