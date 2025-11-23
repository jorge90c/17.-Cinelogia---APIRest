package com.proyecto.cinelogia.service;

import com.proyecto.cinelogia.model.Pelicula;
import java.util.List;

public interface PeliculaService {
    List<Pelicula> listarPeliculas();
    Pelicula buscarporId(Long id);
    List<Pelicula> buscarPorTitulo(String titulo);
    List<Pelicula> buscarPorGenero(String genero);
    List<Pelicula> buscarPorNombreDeActor(String nombreActor);
    Pelicula actualizar(Pelicula pelicula);
    Pelicula actualizarPorId(Long id, Pelicula peliculaActualizado);
    Pelicula guardarPelicula(Pelicula pelicula);
    boolean eliminarPorId(Long id);
}
