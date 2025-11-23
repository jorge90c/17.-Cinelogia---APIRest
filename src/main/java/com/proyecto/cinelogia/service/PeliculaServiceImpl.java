package com.proyecto.cinelogia.service;
import com.proyecto.cinelogia.dao.PeliculaDao;
import com.proyecto.cinelogia.model.Pelicula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaServiceImpl implements PeliculaService {

    @Autowired
    private PeliculaDao peliculaDao;

    @Override
    public List<Pelicula> listarPeliculas() {
        return peliculaDao.listarPeliculas();
    }

    @Override
    public Pelicula buscarporId(Long id) {
        return peliculaDao.buscarporId(id);
    }

    @Override
    public List<Pelicula> buscarPorTitulo(String titulo) {
        return peliculaDao.buscarPorTitulo(titulo);
    }

    @Override
    public List<Pelicula> buscarPorGenero(String genero) {
        return peliculaDao.buscarPorGenero(genero);
    }

    @Override
    public List<Pelicula> buscarPorNombreDeActor(String nombreActor) {
        return peliculaDao.buscarPorNombreDeActor(nombreActor);
    }

    @Override
    public Pelicula actualizar(Pelicula pelicula) {
        return peliculaDao.actualizar(pelicula);
    }

    @Override
    public Pelicula actualizarPorId(Long id, Pelicula peliculaActualizado) {
        return peliculaDao.actualizarPorId(id, peliculaActualizado);
    }

    @Override
    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaDao.guardarPelicula(pelicula);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        return peliculaDao.eliminarPorId(id);
    }
}

