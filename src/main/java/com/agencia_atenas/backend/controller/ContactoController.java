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

@Tag(name = "Gestión de contactos", description = "Consulta, registro, edición e historial de contactos")
@RestController
@RequestMapping("/api/contactos")
public class ContactoController {
    private final UsuarioService usuarios;
    private final ContactoService gestion;
    public ContactoController(UsuarioService usuarios,ContactoService gestion) {
        this.usuarios=usuarios;
        this.gestion=gestion;
    }

    @Operation(summary = "Listar contactos")
    @GetMapping
    public List<Contacto> listar(@Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.listar(usuarios.autenticar(auth)); }
    @Operation(summary = "Consultar un contacto")
    @GetMapping("/{id}")
    public Contacto obtener(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.obtener(id,usuarios.autenticar(auth)); }
    @Operation(summary = "Crear un contacto")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Long> crear(@RequestBody ContactoRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        return Map.of("id_contacto",gestion.crear(datos,usuarios.autenticar(auth)));
    }
    @Operation(summary = "Editar un contacto")
    @PatchMapping("/{id}")
    public Map<String,Long> editar(@PathVariable long id,@RequestBody ContactoRequest datos, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) {
        gestion.editar(id,datos,usuarios.autenticar(auth));
        return Map.of("id_contacto",id);
    }
    @Operation(summary = "Consultar el historial de un contacto")
    @GetMapping("/{id}/historial")
    public List<Map<String,Object>> historial(@PathVariable long id, @Parameter(hidden = true) @RequestHeader(value="Authorization",required=false) String auth) { return gestion.historial(id,usuarios.autenticar(auth)); }
}
