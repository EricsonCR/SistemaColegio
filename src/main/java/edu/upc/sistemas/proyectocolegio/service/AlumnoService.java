package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Alumno;

import java.util.List;

public interface AlumnoService {

    Alumno guardar(Alumno alumno);

    List<Alumno> listar();

    Alumno buscarPorId(Integer id);

    void eliminar(Integer id);
}