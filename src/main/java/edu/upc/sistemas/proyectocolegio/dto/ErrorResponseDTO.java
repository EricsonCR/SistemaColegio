package edu.upc.sistemas.proyectocolegio.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseDTO {

    private LocalDateTime fecha;

    private Integer status;

    private String mensaje;
}