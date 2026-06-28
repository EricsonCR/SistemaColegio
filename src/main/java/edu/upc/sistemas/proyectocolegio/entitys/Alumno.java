package edu.upc.sistemas.proyectocolegio.entitys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Alumno")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdAlumno")
    private Integer idAlumno;

    @Column(name = "Imagen")
    private String imagen;

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "Apellido")
    private String apellido;

    @Column(name = "Email")
    private String email;

    @Column(name = "Direccion")
    private String direccion;

    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "Apoderado1Nombre")
    private String apoderado1Nombre;

    @Column(name = "Apoderado1Direccion")
    private String apoderado1Direccion;

    @Column(name = "Apoderado1Telefono")
    private String apoderado1Telefono;

    @Column(name = "Apoderado1Nota")
    private String apoderado1Nota;

    @Column(name = "Apoderado2Nombre")
    private String apoderado2Nombre;

    @Column(name = "Apoderado2Direccion")
    private String apoderado2Direccion;

    @Column(name = "Apoderado2Telefono")
    private String apoderado2Telefono;

    @Column(name = "Apoderado2Nota")
    private String apoderado2Nota;

    @Column(name = "Activo")
    private Boolean activo;

    @Column(name = "FechaRegistro")
    private LocalDateTime fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "IdUsuario")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Usuario usuario;
}