package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.dto.CalificacionDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Calificacion;
import edu.upc.sistemas.proyectocolegio.mapper.CalificacionMapper;
import edu.upc.sistemas.proyectocolegio.service.CalificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/calificaciones")
@RequiredArgsConstructor
public class CalificacionController {

    private final CalificacionService service;

    @GetMapping
    public List<CalificacionDTO> listar() {

        return service.listar()
                .stream()
                .map(CalificacionMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public CalificacionDTO buscarPorId(
            @PathVariable Integer id) {

        return CalificacionMapper.toDTO(
                service.buscarPorId(id)
        );
    }

    @PostMapping
    public Calificacion guardar(@RequestBody Calificacion calificacion) {
        return service.guardar(calificacion);
    }

    @PutMapping("/{id}")
    public Calificacion actualizar(
            @PathVariable Integer id,
            @RequestBody Calificacion calificacion) {

        calificacion.setIdCalificacion(id);
        return service.guardar(calificacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}