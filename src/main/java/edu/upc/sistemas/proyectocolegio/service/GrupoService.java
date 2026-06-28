package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Grupo;

import java.util.List;

public interface GrupoService {

    Grupo guardar(Grupo grupo);

    List<Grupo> listar();

    Grupo buscarPorId(Integer id);

    void eliminar(Integer id);
}