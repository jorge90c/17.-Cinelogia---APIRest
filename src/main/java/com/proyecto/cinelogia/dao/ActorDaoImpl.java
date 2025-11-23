package com.proyecto.cinelogia.dao;
import com.proyecto.cinelogia.model.Actor;
import com.proyecto.cinelogia.repository.ActorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ActorDaoImpl implements ActorDao {

    @Autowired 
    ActorRepository actorRepository;

    @Override
    public List<Actor> listarActores() {
        return actorRepository.findAll();
    }

    @Override
    public Actor buscarPorId(Long id) {
        return actorRepository.findById(id).orElse(null);
    }

    @Override
    public Actor guardarActor(Actor actor) {
        return actorRepository.save(actor);
    }

    @Override
    public Actor actualizar(Actor actor) {
        return actorRepository.save(actor);
    }
    
    @Override
    public Actor actualizarPorId(Long id ,Actor actorActualizado) {
        if (actorRepository.findById(id).isPresent()) {
            Actor actorExistente = actorRepository.findById(id).get();
            if (actorActualizado.getNombre() != null) {
                actorExistente.setNombre(actorActualizado.getNombre());
            }
            if (actorActualizado.getFechaNacimiento() != null) {
                actorExistente.setFechaNacimiento(actorActualizado.getFechaNacimiento());
            }
            if (actorActualizado.getPaisNacimiento() != null) {
                actorExistente.setPaisNacimiento(actorActualizado.getPaisNacimiento());
            }
            if (actorActualizado.getPeliculas() != null) {
                actorExistente.setPeliculas(actorActualizado.getPeliculas());
            }
            return actorRepository.save(actorExistente);
        }
        else {
            return null;
        }
    }

    @Override
    public boolean eliminarPorId(Long id) {
        actorRepository.deleteById(id);
        return !actorRepository.existsById(id);
    }
}

