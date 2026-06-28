package edu.upc.sistemas.proyectocolegio.service;

import edu.upc.sistemas.proyectocolegio.entitys.UsuarioPermiso;

import java.util.List;

public interface UsuarioPermisoService {

    UsuarioPermiso guardar(UsuarioPermiso usuarioPermiso);

    List<UsuarioPermiso> listar();
}