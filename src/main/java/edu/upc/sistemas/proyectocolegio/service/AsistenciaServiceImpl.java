package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Asistencia;
import edu.upc.sistemas.proyectocolegio.repositories.AsistenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AsistenciaServiceImpl implements AsistenciaService {

    private final AsistenciaRepository repository;

    @Override
    public Asistencia guardar(Asistencia asistencia) {
        return repository.save(asistencia);
    }

    @Override
    public List<Asistencia> listar() {
        return repository.findAll();
    }

    @Override
    public Asistencia buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}