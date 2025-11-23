package com.proyecto.cinelogia.repository;

import com.proyecto.cinelogia.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
    List<Pelicula> findByGeneroIgnoreCase(String genero);
    List<Pelicula> findByActoresNombreContainingIgnoreCase(String actores);
}

