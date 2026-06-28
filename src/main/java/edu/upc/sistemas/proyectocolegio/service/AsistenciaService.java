package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Asistencia;

import java.util.List;

public interface AsistenciaService {

    Asistencia guardar(Asistencia asistencia);

    List<Asistencia> listar();

    Asistencia buscarPorId(Integer id);

    void eliminar(Integer id);
}