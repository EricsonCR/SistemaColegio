package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Bloque;

import java.util.List;

public interface BloqueService {

    Bloque guardar(Bloque bloque);

    List<Bloque> listar();

    Bloque buscarPorId(Integer id);

    void eliminar(Integer id);
}