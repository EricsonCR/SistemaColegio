package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Calificacion;
import edu.upc.sistemas.proyectocolegio.repositories.CalificacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CalificacionServiceImpl implements CalificacionService {

    private final CalificacionRepository repository;

    @Override
    public Calificacion guardar(Calificacion calificacion) {
        return repository.save(calificacion);
    }

    @Override
    public List<Calificacion> listar() {
        return repository.findAll();
    }

    @Override
    public Calificacion buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}