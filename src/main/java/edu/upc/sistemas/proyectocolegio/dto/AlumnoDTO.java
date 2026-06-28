package edu.upc.sistemas.proyectocolegio.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumnoDTO {

    private Integer idAlumno;

    private String nombre;

    private String apellido;

    private String email;

    private String telefono;

    private Boolean activo;

    private Integer idUsuario;

    private String nombreUsuario;
}