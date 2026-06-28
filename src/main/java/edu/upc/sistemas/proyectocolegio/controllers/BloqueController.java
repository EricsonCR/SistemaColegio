package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.Bloque;
import edu.upc.sistemas.proyectocolegio.service.BloqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bloques")
@RequiredArgsConstructor
public class BloqueController {

    private final BloqueService service;

    @GetMapping
    public List<Bloque> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Bloque buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Bloque guardar(@RequestBody Bloque bloque) {
        return service.guardar(bloque);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}