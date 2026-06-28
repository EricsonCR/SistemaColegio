package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.AlumnoGrupo;

import java.util.List;

public interface AlumnoGrupoService {

    AlumnoGrupo guardar(AlumnoGrupo alumnoGrupo);

    List<AlumnoGrupo> listar();

    AlumnoGrupo buscarPorId(Integer id);

    void eliminar(Integer id);
}