package edu.upc.sistemas.proyectocolegio.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDTO {

    private Integer idUsuario;

    private String nombre;

    private String email;

    private String login;

    private String cargo;

    private Boolean condicion;
}