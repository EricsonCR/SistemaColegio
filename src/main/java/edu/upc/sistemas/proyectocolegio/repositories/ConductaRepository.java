package edu.upc.sistemas.proyectocolegio.repositories;

import edu.upc.sistemas.proyectocolegio.entitys.Conducta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConductaRepository extends JpaRepository<Conducta, Integer> {
}