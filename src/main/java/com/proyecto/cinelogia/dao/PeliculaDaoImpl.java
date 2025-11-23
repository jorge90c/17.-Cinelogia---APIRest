package com.proyecto.cinelogia.dao;
import com.proyecto.cinelogia.model.Pelicula;
import com.proyecto.cinelogia.repository.PeliculaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PeliculaDaoImpl implements PeliculaDao {

    @Autowired 
    PeliculaRepository peliculaRepository;

    @Override
    public List<Pelicula> listarPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    public Pelicula buscarporId(Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }

    @Override
    public List<Pelicula> buscarPorTitulo(String titulo) {
        return peliculaRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    public List<Pelicula> buscarPorGenero(String genero) {
        return peliculaRepository.findByGeneroIgnoreCase(genero);
    }

    @Override
    public List<Pelicula> buscarPorNombreDeActor(String nombreActor) {
        return peliculaRepository.findByActoresNombreContainingIgnoreCase(nombreActor);
    }

    @Override
    public Pelicula actualizar(Pelicula pelicula){
        return peliculaRepository.save(pelicula);
    }

    @Override
    public Pelicula actualizarPorId(Long id ,Pelicula peliculaActualizado){
        if (peliculaRepository.findById(id).isPresent()) {
            Pelicula peliculaExistente = peliculaRepository.findById(id).get();
            if (peliculaActualizado.getTitulo() != null) {
                peliculaExistente.setTitulo(peliculaActualizado.getTitulo());
            }
            if (peliculaActualizado.getAnio() != null) {
                peliculaExistente.setAnio(peliculaActualizado.getAnio());
            } 
            if (peliculaActualizado.getDuracion() != null) {
                peliculaExistente.setDuracion(peliculaActualizado.getDuracion());
            }
            if (peliculaActualizado.getPais() != null) {
                peliculaExistente.setPais(peliculaActualizado.getPais());
            }
            if (peliculaActualizado.getDireccion() != null) {
                peliculaExistente.setDireccion(peliculaActualizado.getDireccion());
            }
            if (peliculaActualizado.getGenero() != null) {
                peliculaExistente.setGenero(peliculaActualizado.getGenero());
            }
            if (peliculaActualizado.getSinopsis() != null) {
                peliculaExistente.setSinopsis(peliculaActualizado.getSinopsis());
            }
            if (peliculaActualizado.getImagenPortada() != null) {
                peliculaExistente.setImagenPortada(peliculaActualizado.getImagenPortada()); 
            }
            
            if (peliculaActualizado.getActores() != null) {
                peliculaExistente.setActores(peliculaActualizado.getActores());
            }
            return peliculaRepository.save(peliculaExistente);
        }
        else {
            return null;
        }
    }

    @Override
    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        peliculaRepository.deleteById(id);
        if (peliculaRepository.existsById(id)) {
            return false;
        } else {
            return true;
        }
    }
}
