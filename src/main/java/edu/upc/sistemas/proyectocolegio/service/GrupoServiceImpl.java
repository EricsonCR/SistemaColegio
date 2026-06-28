package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Grupo;
import edu.upc.sistemas.proyectocolegio.repositories.GrupoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GrupoServiceImpl implements GrupoService {

    private final GrupoRepository repository;

    @Override
    public Grupo guardar(Grupo grupo) {
        return repository.save(grupo);
    }

    @Override
    public List<Grupo> listar() {
        return repository.findAll();
    }

    @Override
    public Grupo buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}