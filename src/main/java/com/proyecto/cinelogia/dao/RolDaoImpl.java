package com.proyecto.cinelogia.dao;
import com.proyecto.cinelogia.model.Rol;
import com.proyecto.cinelogia.repository.RolRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RolDaoImpl implements RolDao {

    @Autowired 
    RolRepository rolRepository;

    @Override
    public List<Rol> listarRoles() {
        return rolRepository.findAll();
    }

    @Override
    public Rol buscarPorId(Long id) {
        return rolRepository.findById(id).orElse(null);
    }

    @Override
    public Rol guardarRol(Rol rol) {
        return rolRepository.save(rol);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        rolRepository.deleteById(id);
        return !rolRepository.existsById(id);
    }
}

