package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Conducta;
import edu.upc.sistemas.proyectocolegio.repositories.ConductaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConductaServiceImpl implements ConductaService {

    private final ConductaRepository repository;

    @Override
    public Conducta guardar(Conducta conducta) {
        return repository.save(conducta);
    }

    @Override
    public List<Conducta> listar() {
        return repository.findAll();
    }

    @Override
    public Conducta buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}