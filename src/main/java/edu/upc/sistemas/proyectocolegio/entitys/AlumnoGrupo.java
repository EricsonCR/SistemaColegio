package edu.upc.sistemas.proyectocolegio.entitys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "AlumnoGrupo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumnoGrupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdAlumnoGrupo")
    private Integer idAlumnoGrupo;

    @ManyToOne
    @JoinColumn(name = "IdAlumno")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "IdGrupo")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Grupo grupo;
}