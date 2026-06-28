package edu.upc.sistemas.proyectocolegio.repositories;

import edu.upc.sistemas.proyectocolegio.entitys.UsuarioPermiso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioPermisoRepository
        extends JpaRepository<UsuarioPermiso,Integer> {
}