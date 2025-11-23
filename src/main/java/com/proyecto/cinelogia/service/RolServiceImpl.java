package com.proyecto.cinelogia.service;
import com.proyecto.cinelogia.dao.RolDao;
import com.proyecto.cinelogia.model.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolDao rolDao;

    @Override
    public List<Rol> listarRoles() {
        return rolDao.listarRoles();
    }

    @Override
    public Rol buscarPorId(Long id) {
        return rolDao.buscarPorId(id);
    }

    @Override
    public Rol guardarRol(Rol rol) {
        return rolDao.guardarRol(rol);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        return rolDao.eliminarPorId(id);
    }
}

