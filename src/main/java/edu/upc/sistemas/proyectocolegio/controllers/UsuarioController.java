package edu.upc.sistemas.proyectocolegio.controllers;


import edu.upc.sistemas.proyectocolegio.dto.UsuarioDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Usuario;
import edu.upc.sistemas.proyectocolegio.exception.ResourceNotFoundException;
import edu.upc.sistemas.proyectocolegio.mapper.UsuarioMapper;
import edu.upc.sistemas.proyectocolegio.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping
    public List<UsuarioDTO> listar() {

        return service.listar()
                .stream()
                .map(UsuarioMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UsuarioDTO buscarPorId(
            @PathVariable Integer id) {

        Usuario usuario =
                service.buscarPorId(id);

        if(usuario == null){
            throw new ResourceNotFoundException(
                    "Usuario no encontrado"
            );
        }

        return UsuarioMapper.toDTO(usuario);
    }

    @PostMapping
    public UsuarioDTO guardar(@RequestBody Usuario usuario) {

        Usuario nuevo =
                service.guardar(usuario);

        return UsuarioMapper.toDTO(nuevo);
    }

    @PutMapping("/{id}")
    public UsuarioDTO actualizar(
            @PathVariable Integer id,
            @RequestBody Usuario usuario) {

        usuario.setIdUsuario(id);

        Usuario actualizado =
                service.guardar(usuario);

        return UsuarioMapper.toDTO(actualizado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}