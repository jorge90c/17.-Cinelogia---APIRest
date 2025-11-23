package com.proyecto.cinelogia.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo")
    private String titulo;
    @Column(name = "anio")
    private Integer anio;
    @Column(name = "duracion")
    private Integer duracion;
    @Column(name = "pais")
    private String pais;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "genero")
    private String genero;
    @Column(name = "sinopsis",length = 2000)
    private String sinopsis;
    @Column(name = "imagen_portada")
    private String imagenPortada;

    @ManyToMany
    @JoinTable(
        name = "pelicula_actor",
        joinColumns = @JoinColumn(name = "pelicula_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    @JsonIgnoreProperties("peliculas")
    private List<Actor> actores;

}

