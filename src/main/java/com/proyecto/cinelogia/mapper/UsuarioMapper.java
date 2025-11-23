package com.proyecto.cinelogia.mapper;
import com.proyecto.cinelogia.model.Usuario;
import com.proyecto.cinelogia.dto.UsuarioResponseDTO;
import com.proyecto.cinelogia.dto.UsuarioRolUpdateDTO;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    // Entidad -> DTO de respuesta
    @Mapping(source = "rol.nombre", target = "rolNombre")
    UsuarioResponseDTO toResponseDTO(Usuario usuario);

    // Lista de entidades -> lista de DTOs
    List<UsuarioResponseDTO> toResponseDTOList(List<Usuario> usuarios);

    // DTO de actualización de rol -> actualiza solo el rolId en Usuario
    @Mapping(source = "rolId", target = "rol.id")
    @Mapping(source = "usuarioId", target = "id")
    Usuario toEntityFromRolUpdate(UsuarioRolUpdateDTO dto);
}

