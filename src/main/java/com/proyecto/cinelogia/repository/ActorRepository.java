package com.proyecto.cinelogia.repository;
import com.proyecto.cinelogia.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorRepository extends JpaRepository<Actor, Long> {
}

