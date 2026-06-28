package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Conducta;

import java.util.List;

public interface ConductaService {

    Conducta guardar(Conducta conducta);

    List<Conducta> listar();

    Conducta buscarPorId(Integer id);

    void eliminar(Integer id);
}