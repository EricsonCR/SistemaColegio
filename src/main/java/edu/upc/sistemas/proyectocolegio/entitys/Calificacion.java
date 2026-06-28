package edu.upc.sistemas.proyectocolegio.entitys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Calificacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdCalificacion")
    private Integer idCalificacion;

    @Column(name = "Nota")
    private Double nota;

    @ManyToOne
    @JoinColumn(name = "IdAlumno")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "IdBloque")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Bloque bloque;
}