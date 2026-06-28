package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.Conducta;
import edu.upc.sistemas.proyectocolegio.service.ConductaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conductas")
@RequiredArgsConstructor
public class ConductaController {

    private final ConductaService service;

    @GetMapping
    public List<Conducta> listar() {
        return service.listar();
    }

    @PostMapping
    public Conducta guardar(@RequestBody Conducta conducta) {
        return service.guardar(conducta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    @GetMapping("/{id}")
    public Conducta buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Conducta actualizar(
            @PathVariable Integer id,
            @RequestBody Conducta conducta) {

        conducta.setIdConducta(id);
        return service.guardar(conducta);
    }
}