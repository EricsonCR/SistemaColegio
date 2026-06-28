package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.Asistencia;
import edu.upc.sistemas.proyectocolegio.service.AsistenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/asistencias")
@RequiredArgsConstructor
public class AsistenciaController {

    private final AsistenciaService service;

    @GetMapping
    public List<Asistencia> listar() {
        return service.listar();
    }

    @PostMapping
    public Asistencia guardar(@RequestBody Asistencia asistencia) {
        return service.guardar(asistencia);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}