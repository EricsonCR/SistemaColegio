package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.Permiso;

import java.util.List;

public interface PermisoService {

    Permiso guardar(Permiso permiso);

    List<Permiso> listar();

    Permiso buscarPorId(Integer id);

    void eliminar(Integer id);
}