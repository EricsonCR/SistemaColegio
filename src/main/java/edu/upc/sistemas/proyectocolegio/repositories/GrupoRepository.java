package edu.upc.sistemas.proyectocolegio.repositories;

import edu.upc.sistemas.proyectocolegio.entitys.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoRepository extends JpaRepository<Grupo,Integer> {
}