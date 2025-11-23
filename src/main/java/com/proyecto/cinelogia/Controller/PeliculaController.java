package com.proyecto.cinelogia.Controller;
import com.proyecto.cinelogia.model.Pelicula;
import com.proyecto.cinelogia.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    @GetMapping
    public ResponseEntity<List<Pelicula>> listarPeliculas() {
        return ResponseEntity.ok(peliculaService.listarPeliculas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> buscarPorId(@PathVariable Long id) {
        Pelicula pelicula = peliculaService.buscarporId(id);
        if (pelicula != null) {
            return ResponseEntity.ok(pelicula);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscar/t/{titulo}")
    public ResponseEntity<List<Pelicula>> buscarPorTitulo(@PathVariable String titulo) {
    List<Pelicula> peliculas = peliculaService.buscarPorTitulo(titulo);
    if (peliculas != null && !peliculas.isEmpty()) {
        return ResponseEntity.ok(peliculas);
    } else {
        return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscar/g/{genero}")
    public ResponseEntity<List<Pelicula>> buscarPorGenero(@PathVariable String genero) {
    List<Pelicula> peliculas = peliculaService.buscarPorGenero(genero);
    if (peliculas != null && !peliculas.isEmpty()) {
        return ResponseEntity.ok(peliculas);
    
    } else {
        return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscar/a/{nombreActor}")
    public ResponseEntity<List<Pelicula>> buscarPorNombreDeActor(@PathVariable String nombreActor) {
        List<Pelicula> peliculas = peliculaService.buscarPorNombreDeActor(nombreActor);
        if (peliculas != null && !peliculas.isEmpty()) {
            return ResponseEntity.ok(peliculas);
        } else {
            return ResponseEntity.notFound().build();
        }   
    }

    @PostMapping
    public ResponseEntity<Pelicula> guardarPelicula(@RequestBody Pelicula pelicula) {
        Pelicula nueva = peliculaService.guardarPelicula(pelicula);
        return ResponseEntity.ok(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id, @RequestBody Pelicula peliculaActualizada) {
        Pelicula existente = peliculaService.buscarporId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        peliculaActualizada.setId(id); // Asegura que el ID sea el correcto
        Pelicula actualizada = peliculaService.actualizar(peliculaActualizada);
        return ResponseEntity.ok(actualizada);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarParcialmente(@PathVariable Long id, @RequestBody Pelicula peliculaActualizada) {
        Pelicula existente = peliculaService.buscarporId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        Pelicula actualizada = peliculaService.actualizarPorId(id, peliculaActualizada);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        boolean eliminado = peliculaService.eliminarPorId(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

