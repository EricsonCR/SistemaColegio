package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Calificacion;

import java.util.List;

public interface CalificacionService {

    Calificacion guardar(Calificacion calificacion);

    List<Calificacion> listar();

    Calificacion buscarPorId(Integer id);

    void eliminar(Integer id);
}