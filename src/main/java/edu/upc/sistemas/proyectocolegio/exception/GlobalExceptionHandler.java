package edu.upc.sistemas.proyectocolegio.exception;

import edu.upc.sistemas.proyectocolegio.dto.ErrorResponseDTO;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFound(
            ResourceNotFoundException ex){

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(
                        ErrorResponseDTO.builder()
                                .fecha(LocalDateTime.now())
                                .status(404)
                                .mensaje(ex.getMessage())
                                .build()
                );
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadRequest(
            BadRequestException ex){

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(
                        ErrorResponseDTO.builder()
                                .fecha(LocalDateTime.now())
                                .status(400)
                                .mensaje(ex.getMessage())
                                .build()
                );
    }
}