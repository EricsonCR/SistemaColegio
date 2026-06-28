package edu.upc.sistemas.proyectocolegio.repositories;

import edu.upc.sistemas.proyectocolegio.entitys.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermisoRepository
        extends JpaRepository<Permiso,Integer> {
}