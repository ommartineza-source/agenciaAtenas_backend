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

@Tag(name = "Gestión de organizaciones", description = "Consulta, registro, edición e historial de organizaciones")
@RestController
@RequestMapping("/api/organizaciones")
public class OrganizacionController {
    private final UsuarioService usuarios;
    private final OrganizacionService gestion;
    public OrganizacionController(UsuarioService usuarios,OrganizacionService gestion) {
        this.usuarios=usuarios;
        this.gestion=gestion;
    }

    @Operation(summary = "Listar organizaciones")
    @GetMapping
    public List<Organizacion> listar(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.listar(usuarios.autenticar(auth)); }
    @Operation(summary = "Consultar una organización")
    @GetMapping("/{id}")
    public Organizacion obtener(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.obtener(id,usuarios.autenticar(auth)); }
    @Operation(summary = "Crear una organización")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Long> crear(@RequestBody OrganizacionRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        return Map.of("id_organizacion",gestion.crear(datos,usuarios.autenticar(auth)));
    }
    @Operation(summary = "Editar una organización")
    @PatchMapping("/{id}")
    public Map<String,Long> editar(@PathVariable long id,@RequestBody OrganizacionRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        gestion.editar(id,datos,usuarios.autenticar(auth));
        return Map.of("id_organizacion",id);
    }
    @Operation(summary = "Consultar el historial de una organización")
    @GetMapping("/{id}/historial")
    public List<Map<String,Object>> historial(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.historial(id,usuarios.autenticar(auth)); }
}
