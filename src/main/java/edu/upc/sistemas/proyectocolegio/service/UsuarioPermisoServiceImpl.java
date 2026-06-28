package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.UsuarioPermiso;
import edu.upc.sistemas.proyectocolegio.repositories.UsuarioPermisoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioPermisoServiceImpl
        implements UsuarioPermisoService {

    private final UsuarioPermisoRepository repository;

    @Override
    public UsuarioPermiso guardar(UsuarioPermiso usuarioPermiso) {
        return repository.save(usuarioPermiso);
    }

    @Override
    public List<UsuarioPermiso> listar() {
        return repository.findAll();
    }
}