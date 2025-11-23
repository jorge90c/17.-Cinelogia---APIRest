package com.proyecto.cinelogia.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {
    private Long id;
    private String username;
    private String correo;
    private String nombre;
    private String apellido;
    private String rolNombre; // mostramos solo el nombre del rol
}

