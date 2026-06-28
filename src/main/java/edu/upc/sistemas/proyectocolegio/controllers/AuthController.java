package edu.upc.sistemas.proyectocolegio.controllers;

import edu.upc.sistemas.proyectocolegio.dto.LoginRequestDTO;
import edu.upc.sistemas.proyectocolegio.dto.LoginResponseDTO;
import edu.upc.sistemas.proyectocolegio.entitys.Usuario;
import edu.upc.sistemas.proyectocolegio.security.JwtService;
import edu.upc.sistemas.proyectocolegio.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;


    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO request) {

        Usuario usuario =
                usuarioService.buscarPorLogin(request.getLogin());

        if (usuario == null) {
            throw new RuntimeException("Usuario no existe");
        }

        if (!passwordEncoder.matches(
                request.getClave(),
                usuario.getClave())) {

            throw new RuntimeException(
                    "Credenciales incorrectas"
            );
        }

        String token =
                jwtService.generateToken(usuario.getLogin());

        return new LoginResponseDTO(token);
    }
}