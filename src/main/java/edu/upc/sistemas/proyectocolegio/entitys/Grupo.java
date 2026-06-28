package edu.upc.sistemas.proyectocolegio.entitys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Grupo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdGrupo")
    private Integer idGrupo;

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "Favorito")
    private Boolean favorito;

    @ManyToOne
    @JoinColumn(name = "IdUsuario")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Usuario usuario;
}