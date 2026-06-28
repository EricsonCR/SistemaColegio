package edu.upc.sistemas.proyectocolegio.repositories;

import edu.upc.sistemas.proyectocolegio.entitys.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsistenciaRepository extends JpaRepository<Asistencia,Integer> {
}