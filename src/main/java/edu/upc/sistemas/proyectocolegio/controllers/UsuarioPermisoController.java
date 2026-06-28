package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.UsuarioPermiso;
import edu.upc.sistemas.proyectocolegio.service.UsuarioPermisoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario-permisos")
@RequiredArgsConstructor
public class UsuarioPermisoController {

    private final UsuarioPermisoService service;

    @GetMapping
    public List<UsuarioPermiso> listar() {
        return service.listar();
    }

    @PostMapping
    public UsuarioPermiso guardar(
            @RequestBody UsuarioPermiso usuarioPermiso) {

        return service.guardar(usuarioPermiso);
    }
}