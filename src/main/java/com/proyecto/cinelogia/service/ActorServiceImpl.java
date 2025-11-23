package com.proyecto.cinelogia.service;
import com.proyecto.cinelogia.dao.ActorDao;
import com.proyecto.cinelogia.model.Actor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActorServiceImpl implements ActorService {

    @Autowired
    private ActorDao actorDao;

    @Override
    public List<Actor> listarActores() {
        return actorDao.listarActores();
    }

    @Override
    public Actor buscarPorId(Long id) {
        return actorDao.buscarPorId(id);
    }

    @Override
    public Actor guardarActor(Actor actor) {
        return actorDao.guardarActor(actor);
    }

    @Override
    public Actor actualizar(Actor actor) {
        return actorDao.actualizar(actor);
    }

    @Override
    public Actor actualizarPorId(Long id, Actor actorActualizado) {
        return actorDao.actualizarPorId(id, actorActualizado);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        return actorDao.eliminarPorId(id);
    }
}
