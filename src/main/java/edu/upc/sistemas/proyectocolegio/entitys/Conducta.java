package edu.upc.sistemas.proyectocolegio.entitys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "Conducta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conducta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdConducta")
    private Integer idConducta;

    @Column(name = "Tipo")
    private Integer tipo;

    @Column(name = "Fecha")
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "IdAlumno")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "IdGrupo")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Grupo grupo;
}