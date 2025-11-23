package com.proyecto.cinelogia.dao;
import com.proyecto.cinelogia.model.Rol;
import java.util.List;

public interface RolDao {

    List<Rol> listarRoles();

    Rol buscarPorId(Long id);

    Rol guardarRol(Rol rol);

    boolean eliminarPorId(Long id);
}

