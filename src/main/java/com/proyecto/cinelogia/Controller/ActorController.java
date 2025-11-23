package com.proyecto.cinelogia.Controller;
import com.proyecto.cinelogia.model.Actor;
import com.proyecto.cinelogia.service.ActorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actores")
public class ActorController {

    @Autowired
    private ActorService actorService;

    @GetMapping
    public ResponseEntity<List<Actor>> listarActores() {
        return ResponseEntity.ok(actorService.listarActores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Actor> buscarPorId(@PathVariable Long id) {
        Actor actor = actorService.buscarPorId(id);
        if (actor != null) {
            return ResponseEntity.ok(actor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Actor> guardarActor(@RequestBody Actor actor) {
        Actor nuevoActor = actorService.guardarActor(actor);
        return ResponseEntity.ok(nuevoActor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Actor> actualizar(@PathVariable Long id, @RequestBody Actor actorActualizado) {
        Actor actorExistente = actorService.buscarPorId(id);
        if (actorExistente == null) {
            return ResponseEntity.notFound().build();
            }
        Actor actualizado = actorService.actualizar(actorActualizado);
        return ResponseEntity.ok(actualizado);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Actor> actualizarPorId(@PathVariable Long id, @RequestBody Actor actorActualizado) {
        Actor actorExistente = actorService.buscarPorId(id);
        if (actorExistente== null) {
            return ResponseEntity.notFound().build();
        } else {
            Actor actualizado = actorService.actualizarPorId(id, actorActualizado);
            return ResponseEntity.ok(actualizado);            
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        boolean eliminado = actorService.eliminarPorId(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

