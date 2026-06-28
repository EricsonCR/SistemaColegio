package edu.upc.sistemas.proyectocolegio.entitys;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "UsuarioPermiso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioPermiso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdUsuarioPermiso")
    private Integer idUsuarioPermiso;

    @ManyToOne
    @JoinColumn(name = "IdUsuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "IdPermiso")
    private Permiso permiso;
}