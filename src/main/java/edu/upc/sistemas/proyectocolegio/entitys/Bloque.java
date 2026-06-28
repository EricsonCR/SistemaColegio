package edu.upc.sistemas.proyectocolegio.entitys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Bloque")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bloque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdBloque")
    private Integer idBloque;

    @Column(name = "Nombre")
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "IdGrupo")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Grupo grupo;
}