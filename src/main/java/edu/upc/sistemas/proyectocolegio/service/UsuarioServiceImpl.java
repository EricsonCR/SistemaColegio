package edu.upc.sistemas.proyectocolegio.service;


import edu.upc.sistemas.proyectocolegio.entitys.Usuario;
import edu.upc.sistemas.proyectocolegio.repositories.UsuarioRepository;
import edu.upc.sistemas.proyectocolegio.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public Usuario guardar(Usuario usuario) {

        if (usuario.getClave() != null &&
                !usuario.getClave().startsWith("$2a$")) {

            usuario.setClave(
                    passwordEncoder.encode(
                            usuario.getClave()
                    )
            );
        }

        return repository.save(usuario);
    }

    @Override
    public List<Usuario> listar() {
        return repository.findAll();
    }

    @Override
    public Usuario buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public Usuario buscarPorLogin(String login) {

        return repository.findByLogin(login)
                .orElse(null);
    }
}