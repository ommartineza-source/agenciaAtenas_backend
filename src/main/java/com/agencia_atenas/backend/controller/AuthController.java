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

@Tag(name = "Autenticación", description = "Verifica el acceso y consulta el perfil de la cuenta autenticada")
@RestController
@RequestMapping("/api")
public class AuthController {
    private final UsuarioService usuarios;
    public AuthController(UsuarioService usuarios) {
        this.usuarios=usuarios;
    }

    @Operation(summary = "Consultar el perfil de la cuenta autenticada")
    @GetMapping("/perfil")
    public Usuario perfil(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return usuarios.autenticar(auth); }
}
