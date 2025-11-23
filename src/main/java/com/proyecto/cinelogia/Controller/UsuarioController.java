package com.proyecto.cinelogia.Controller;
import com.proyecto.cinelogia.dto.LoginDTO;
import com.proyecto.cinelogia.dto.UsuarioResponseDTO;
import com.proyecto.cinelogia.dto.UsuarioRolUpdateDTO;
import com.proyecto.cinelogia.mapper.UsuarioMapper;
import com.proyecto.cinelogia.model.Usuario;
import com.proyecto.cinelogia.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioMapper usuarioMapper;

    // GET /usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
         List<Usuario> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarioMapper.toResponseDTOList(usuarios));
    }

    // GET /usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable Long id) {
        Usuario usuario = usuarioService.buscarPorId(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuarioMapper.toResponseDTO(usuario));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /usuarios/username/{username}
    @GetMapping("/username/{username}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorUsername(@PathVariable String username) {
        Usuario usuario = usuarioService.buscarPorUsername(username);
        if (usuario != null) {
            return ResponseEntity.ok(usuarioMapper.toResponseDTO(usuario));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /usuarios
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> guardarUsuario(@RequestBody Usuario usuario) {
        Usuario nuevo = usuarioService.guardarUsuario(usuario);
        return ResponseEntity.ok(usuarioMapper.toResponseDTO(nuevo));
    }

    // PUT /usuarios/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id,
                                                                @RequestBody Usuario usuario) {
        usuario.setId(id); // aseguramos que el id de la URL se use
        Usuario actualizado = usuarioService.actualizarUsuario(usuario);
        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /usuarios/{id}
    /*@PatchMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuarioParcial(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario actualizado = usuarioService.actualizarUsuarioPorId(id, usuario);
        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }*/

    // DELETE /usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        boolean eliminado = usuarioService.eliminarPorId(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /usuarios/login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO) {
    boolean valido = usuarioService.validarCredenciales(loginDTO.getUsername(), loginDTO.getPassword());
        if (valido) {
            return ResponseEntity.ok("Login correcto");
        } else {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }   
    }

    // PUT /usuarios/{id}/rol
    @PutMapping("/rol/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizarRol(@PathVariable Long id  ,@RequestBody UsuarioRolUpdateDTO dto) {
        Usuario actualizado = usuarioService.actualizarRol(id, dto.getRolId());
        if (actualizado != null) {
            return ResponseEntity.ok(usuarioMapper.toResponseDTO(actualizado));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}

