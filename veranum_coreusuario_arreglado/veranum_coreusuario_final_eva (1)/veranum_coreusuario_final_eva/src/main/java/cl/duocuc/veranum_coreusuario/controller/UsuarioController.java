package cl.duocuc.veranum_coreusuario.controller;


import cl.duocuc.veranum_coreusuario.dto.ApiResponse;
import cl.duocuc.veranum_coreusuario.dto.UsuarioRequest;
import cl.duocuc.veranum_coreusuario.model.Usuario;
import cl.duocuc.veranum_coreusuario.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController{

private final UsuarioService usuarioService;

@PostMapping
public ResponseEntity<ApiResponse<Usuario>> crearUsuario(@Valid @RequestBody UsuarioRequest request) {
    Usuario usuario = usuarioService.crearUsuario(request);
    return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ApiResponse<>("Usuario creado con éxito", usuario));
    }

@GetMapping
public ResponseEntity<ApiResponse<List<Usuario>>> obtenerTodos() {
    return ResponseEntity.ok(new ApiResponse<>("Lista de usuarios", usuarioService.obtenerTodos()));
    }


@GetMapping("/{id}")
public ResponseEntity<ApiResponse<Usuario>> obtenerPorId(@PathVariable Long id) {
    return ResponseEntity.ok(new ApiResponse<>("Detalle del usuario", usuarioService.obtenerPorId(id)));
    }


@PutMapping("/{id}/bloquear")
public ResponseEntity<ApiResponse<Usuario>> bloquearUsuario(@PathVariable Long id) {
    return ResponseEntity.ok(new ApiResponse<>("Usuario bloqueado", usuarioService.bloquearUsuario(id)));
    }


@GetMapping("/existe/{rut}")
public boolean verificarSiExisteRut(@PathVariable String rut) {
    return usuarioService.existePorRut(rut);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Usuario>> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequest request) {
        Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Usuario actualizado con éxito", usuarioActualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.ok(new ApiResponse<>("Usuario eliminado correctamente", null));
    }


}