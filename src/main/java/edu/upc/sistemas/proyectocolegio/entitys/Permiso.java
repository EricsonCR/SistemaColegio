package edu.upc.sistemas.proyectocolegio.entitys;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Permiso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permiso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdPermiso")
    private Integer idPermiso;

    @Column(name = "Nombre")
    private String nombre;
}