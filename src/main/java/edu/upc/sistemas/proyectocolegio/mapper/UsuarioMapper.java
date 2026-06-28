package edu.upc.sistemas.proyectocolegio.mapper;

import edu.upc.sistemas.proyectocolegio.dto.UsuarioDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Usuario;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario usuario){

        return UsuarioDTO.builder()
                .idUsuario(usuario.getIdUsuario())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .login(usuario.getLogin())
                .cargo(usuario.getCargo())
                .condicion(usuario.getCondicion())
                .build();
    }

}