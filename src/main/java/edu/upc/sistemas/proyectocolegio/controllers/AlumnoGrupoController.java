package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.AlumnoGrupo;
import edu.upc.sistemas.proyectocolegio.service.AlumnoGrupoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alumno-grupo")
@RequiredArgsConstructor
public class AlumnoGrupoController {

    private final AlumnoGrupoService service;

    @GetMapping
    public List<AlumnoGrupo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public AlumnoGrupo buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public AlumnoGrupo guardar(@RequestBody AlumnoGrupo alumnoGrupo) {
        return service.guardar(alumnoGrupo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}