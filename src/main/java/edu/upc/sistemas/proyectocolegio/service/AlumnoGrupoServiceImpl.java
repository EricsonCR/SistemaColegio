package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.AlumnoGrupo;
import edu.upc.sistemas.proyectocolegio.repositories.AlumnoGrupoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumnoGrupoServiceImpl implements AlumnoGrupoService {

    private final AlumnoGrupoRepository repository;

    @Override
    public AlumnoGrupo guardar(AlumnoGrupo alumnoGrupo) {
        return repository.save(alumnoGrupo);
    }

    @Override
    public List<AlumnoGrupo> listar() {
        return repository.findAll();
    }

    @Override
    public AlumnoGrupo buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}