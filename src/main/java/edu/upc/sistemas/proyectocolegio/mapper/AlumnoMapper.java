package edu.upc.sistemas.proyectocolegio.mapper;

import edu.upc.sistemas.proyectocolegio.dto.AlumnoDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Alumno;

public class AlumnoMapper {

    public static AlumnoDTO toDTO(Alumno alumno){

        return AlumnoDTO.builder()
                .idAlumno(alumno.getIdAlumno())
                .nombre(alumno.getNombre())
                .apellido(alumno.getApellido())
                .email(alumno.getEmail())
                .telefono(alumno.getTelefono())
                .activo(alumno.getActivo())
                .idUsuario(
                        alumno.getUsuario().getIdUsuario()
                )
                .nombreUsuario(
                        alumno.getUsuario().getNombre()
                )
                .build();
    }
}