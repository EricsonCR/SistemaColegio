package edu.upc.sistemas.proyectocolegio.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDTO {

    private String login;
    private String clave;
}