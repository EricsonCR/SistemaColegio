package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.dto.GrupoDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Grupo;
import edu.upc.sistemas.proyectocolegio.mapper.GrupoMapper;
import edu.upc.sistemas.proyectocolegio.service.GrupoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/grupos")
@RequiredArgsConstructor
public class GrupoController {

    private final GrupoService service;

    @GetMapping
    public List<GrupoDTO> listar() {
        return service.listar()
                .stream()
                .map(GrupoMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public GrupoDTO buscarPorId(@PathVariable Integer id) {

        return GrupoMapper.toDTO(
                service.buscarPorId(id)
        );
    }

    @PostMapping
    public Grupo guardar(@RequestBody Grupo grupo) {
        return service.guardar(grupo);
    }

    @PutMapping("/{id}")
    public Grupo actualizar(
            @PathVariable Integer id,
            @RequestBody Grupo grupo) {

        grupo.setIdGrupo(id);
        return service.guardar(grupo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}