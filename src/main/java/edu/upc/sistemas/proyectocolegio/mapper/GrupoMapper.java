package edu.upc.sistemas.proyectocolegio.mapper;

import edu.upc.sistemas.proyectocolegio.dto.GrupoDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Grupo;

public class GrupoMapper {

    public static GrupoDTO toDTO(Grupo grupo){

        return GrupoDTO.builder()
                .idGrupo(grupo.getIdGrupo())
                .nombre(grupo.getNombre())
                .favorito(grupo.getFavorito())
                .idUsuario(grupo.getUsuario().getIdUsuario())
                .nombreUsuario(grupo.getUsuario().getNombre())
                .build();
    }

}