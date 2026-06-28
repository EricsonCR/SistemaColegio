package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Bloque;
import edu.upc.sistemas.proyectocolegio.repositories.BloqueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BloqueServiceImpl implements BloqueService {

    private final BloqueRepository repository;

    @Override
    public Bloque guardar(Bloque bloque) {
        return repository.save(bloque);
    }

    @Override
    public List<Bloque> listar() {
        return repository.findAll();
    }

    @Override
    public Bloque buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}