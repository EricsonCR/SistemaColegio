package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Alumno;
import edu.upc.sistemas.proyectocolegio.repositories.AlumnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoRepository repository;

    @Override
    public Alumno guardar(Alumno alumno) {
        return repository.save(alumno);
    }

    @Override
    public List<Alumno> listar() {
        return repository.findAll();
    }

    @Override
    public Alumno buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}