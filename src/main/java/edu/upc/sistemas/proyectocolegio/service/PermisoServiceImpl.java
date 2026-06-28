package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Permiso;
import edu.upc.sistemas.proyectocolegio.repositories.PermisoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermisoServiceImpl implements PermisoService {

    private final PermisoRepository repository;

    @Override
    public Permiso guardar(Permiso permiso) {
        return repository.save(permiso);
    }

    @Override
    public List<Permiso> listar() {
        return repository.findAll();
    }

    @Override
    public Permiso buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}