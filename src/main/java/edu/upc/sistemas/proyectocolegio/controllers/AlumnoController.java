package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.entitys.Alumno;
import edu.upc.sistemas.proyectocolegio.service.AlumnoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import edu.upc.sistemas.proyectocolegio.dto.AlumnoDTO;
import edu.upc.sistemas.proyectocolegio.mapper.AlumnoMapper;
import java.util.List;

@RestController
@RequestMapping("/alumnos")
@RequiredArgsConstructor
public class AlumnoController {

    private final AlumnoService service;

    @GetMapping
    public List<AlumnoDTO> listar() {

        return service.listar()
                .stream()
                .map(AlumnoMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public AlumnoDTO buscarPorId(
            @PathVariable Integer id) {

        return AlumnoMapper.toDTO(
                service.buscarPorId(id)
        );
    }

    @PostMapping
    public Alumno guardar(@RequestBody Alumno alumno) {
        return service.guardar(alumno);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(
            @PathVariable Integer id,
            @RequestBody Alumno alumno) {

        alumno.setIdAlumno(id);

        return service.guardar(alumno);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}