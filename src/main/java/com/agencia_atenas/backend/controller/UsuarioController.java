package com.agencia_atenas.backend.controller;

import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import com.agencia_atenas.backend.dto.*;
import com.agencia_atenas.backend.model.*;
import com.agencia_atenas.backend.service.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Gestión de usuarios", description = "Consulta y registro de cuentas de Agencia Atenas")
@RestController
@RequestMapping("/api")
public class UsuarioController {
    private final UsuarioService usuarios;
    public UsuarioController(UsuarioService usuarios) {
        this.usuarios=usuarios;
    }

    @Operation(summary = "Listar usuarios")
    @GetMapping("/usuarios")
    public List<Usuario> listar(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return usuarios.listar(usuarios.autenticar(auth)); }
    @Operation(summary = "Crear un usuario (requiere supervisor)")
    @PostMapping("/usuarios")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Long> crear(@RequestBody NuevoUsuario datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        usuarios.supervisor(usuarios.autenticar(auth));
        return Map.of("id_usuario",usuarios.crear(datos));
    }
}
