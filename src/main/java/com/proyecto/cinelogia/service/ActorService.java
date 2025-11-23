package com.proyecto.cinelogia.service;

import com.proyecto.cinelogia.model.Actor;
import java.util.List;

public interface ActorService {
    List<Actor> listarActores();
    Actor buscarPorId(Long id);
    Actor guardarActor(Actor actor);
    Actor actualizar(Actor actor);
    Actor actualizarPorId(Long id,Actor actorActualizado);
    boolean eliminarPorId(Long id);
}

