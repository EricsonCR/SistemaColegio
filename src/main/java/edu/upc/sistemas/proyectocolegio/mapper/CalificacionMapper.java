package edu.upc.sistemas.proyectocolegio.mapper;

import edu.upc.sistemas.proyectocolegio.dto.CalificacionDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Calificacion;

public class CalificacionMapper {

    public static CalificacionDTO toDTO(
            Calificacion calificacion){

        return CalificacionDTO.builder()
                .idCalificacion(
                        calificacion.getIdCalificacion()
                )
                .nota(
                        calificacion.getNota()
                )
                .idAlumno(
                        calificacion.getAlumno().getIdAlumno()
                )
                .alumno(
                        calificacion.getAlumno().getNombre()
                                + " "
                                + calificacion.getAlumno().getApellido()
                )
                .idBloque(
                        calificacion.getBloque().getIdBloque()
                )
                .bloque(
                        calificacion.getBloque().getNombre()
                )
                .build();
    }
}