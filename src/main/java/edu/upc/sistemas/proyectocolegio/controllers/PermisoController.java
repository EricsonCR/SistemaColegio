package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.Permiso;
import edu.upc.sistemas.proyectocolegio.service.PermisoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permisos")
@RequiredArgsConstructor
public class PermisoController {

    private final PermisoService service;

    @GetMapping
    public List<Permiso> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Permiso buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Permiso guardar(@RequestBody Permiso permiso) {
        return service.guardar(permiso);
    }

    @PutMapping("/{id}")
    public Permiso actualizar(
            @PathVariable Integer id,
            @RequestBody Permiso permiso) {

        permiso.setIdPermiso(id);
        return service.guardar(permiso);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}