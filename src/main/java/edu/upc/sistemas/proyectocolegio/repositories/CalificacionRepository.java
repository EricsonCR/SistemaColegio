package edu.upc.sistemas.proyectocolegio.repositories;

import edu.upc.sistemas.proyectocolegio.entitys.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalificacionRepository extends JpaRepository<Calificacion,Integer> {
}