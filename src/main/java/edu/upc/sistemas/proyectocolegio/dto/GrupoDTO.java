package edu.upc.sistemas.proyectocolegio.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GrupoDTO {

    private Integer idGrupo;

    private String nombre;

    private Boolean favorito;

    private Integer idUsuario;

    private String nombreUsuario;
}