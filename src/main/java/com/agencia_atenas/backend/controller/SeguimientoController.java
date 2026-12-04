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

@Tag(name = "Seguimientos y recordatorios", description = "Registro de seguimientos y consulta de resultados y recordatorios")
@RestController
@RequestMapping("/api")
public class SeguimientoController {
    private final UsuarioService usuarios;
    private final SeguimientoService gestion;
    public SeguimientoController(UsuarioService usuarios,SeguimientoService gestion) {
        this.usuarios=usuarios;
        this.gestion=gestion;
    }

    @Operation(summary = "Listar recordatorios")
    @GetMapping("/recordatorios")
    public List<Seguimiento> pendientes(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.pendientes(usuarios.autenticar(auth)); }
    @Operation(summary = "Listar seguimientos de una oportunidad")
    @GetMapping("/oportunidades/{id}/seguimientos")
    public List<Seguimiento> historial(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.seguimientos(id,usuarios.autenticar(auth),false); }
    @Operation(summary = "Consultar resultados de una oportunidad")
    @GetMapping("/oportunidades/{id}/resultados")
    public List<Seguimiento> resultados(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.seguimientos(id,usuarios.autenticar(auth),true); }
    @Operation(summary = "Registrar un seguimiento")
    @PostMapping("/oportunidades/{id}/seguimientos")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Long> registrar(@PathVariable long id,@RequestBody SeguimientoRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        return Map.of("id_seguimiento",gestion.registrar(id,datos,usuarios.autenticar(auth)));
    }
}
