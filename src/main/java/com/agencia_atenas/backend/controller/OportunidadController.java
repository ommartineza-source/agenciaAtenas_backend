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

@Tag(name = "Gestión de oportunidades", description = "Consulta y gestión de oportunidades, estados y responsables")
@RestController
@RequestMapping("/api/oportunidades")
public class OportunidadController {
    private final UsuarioService usuarios;
    private final OportunidadService gestion;
    public OportunidadController(UsuarioService usuarios,OportunidadService gestion) {
        this.usuarios=usuarios;
        this.gestion=gestion;
    }

    @Operation(summary = "Listar oportunidades")
    @GetMapping
    public List<Oportunidad> listar(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.listar(usuarios.autenticar(auth)); }
    @Operation(summary = "Consultar una oportunidad")
    @GetMapping("/{id}")
    public Oportunidad obtener(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.obtener(id,usuarios.autenticar(auth)); }
    @Operation(summary = "Crear una oportunidad")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Long> crear(@RequestBody OportunidadRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        return Map.of("id_oportunidad",gestion.crear(datos,usuarios.autenticar(auth)));
    }
    @Operation(summary = "Editar una oportunidad")
    @PatchMapping("/{id}")
    public Map<String,Long> editar(@PathVariable long id,@RequestBody OportunidadRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        gestion.editar(id,datos,usuarios.autenticar(auth));
        return Map.of("id_oportunidad",id);
    }
    @Operation(summary = "Listar oportunidades sin seguimiento")
    @GetMapping("/sin-seguimiento")
    public List<Oportunidad> sinSeguimiento(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.sinSeguimiento(usuarios.autenticar(auth)); }
    @Operation(summary = "Cambiar el estado de una oportunidad")
    @PatchMapping("/{id}/estado")
    public CambioEstado estado(@PathVariable long id,@RequestBody CambioEstado cambio, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        gestion.estado(id,cambio.estado(),usuarios.autenticar(auth));
        return cambio;
    }
    @Operation(summary = "Asignar el responsable de una oportunidad")
    @PatchMapping("/{id}/responsable")
    public Asignacion responsable(@PathVariable long id,@RequestBody Asignacion cambio, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        gestion.asignar(id,cambio.id_responsable(),usuarios.autenticar(auth));
        return cambio;
    }
}
