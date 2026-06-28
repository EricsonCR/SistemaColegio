package edu.upc.sistemas.proyectocolegio.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalificacionDTO {

    private Integer idCalificacion;

    private Double nota;

    private Integer idAlumno;

    private String alumno;

    private Integer idBloque;

    private String bloque;
}