package edu.upc.sistemas.proyectocolegio.entitys;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdUsuario")
    private Integer idUsuario;

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "TipoDocumento")
    private String tipoDocumento;

    @Column(name = "NumDocumento")
    private String numDocumento;

    @Column(name = "Direccion")
    private String direccion;

    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "Email")
    private String email;

    @Column(name = "Cargo")
    private String cargo;

    @Column(name = "Login")
    private String login;

    @Column(name = "Clave")
    private String clave;

    @Column(name = "Imagen")
    private String imagen;

    @Column(name = "Condicion")
    private Boolean condicion;
}