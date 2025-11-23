package com.proyecto.cinelogia.service;
import com.proyecto.cinelogia.model.Rol;
import java.util.List;

public interface RolService {
    List<Rol> listarRoles();
    Rol buscarPorId(Long id);
    Rol guardarRol(Rol rol);
    boolean eliminarPorId(Long id);
}
