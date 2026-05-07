package com.weg.biblioteca.service;

import com.weg.biblioteca.model.Usuario;
import com.weg.biblioteca.repository.usuarioRepository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrarUsuario(Usuario usuario) throws SQLException {
        usuarioRepository.cadastrarUsuario(usuario);

        return usuario;
    }

    public List<Usuario> buscarTodosOsUsuarios() throws SQLException {
        List<Usuario> usuarios = usuarioRepository.buscarTodosOsUsuarios();

        return usuarios;
    }

    public Usuario buscarUsuarioPorId(Long id) throws SQLException {
        Usuario usuario = usuarioRepository.buscarUsuarioPorId(id).orElseThrow(() -> new RuntimeException("O usuário não foi encontrado!"));

        return usuario;
    }

    public Usuario atualizarUsuario(Long id, Usuario usuario) throws SQLException {
        if (!usuarioRepository.existenciaDoUsuarioPorId(id)) {
            throw new RuntimeException("O usuário não foi encontrado!");
        }

        usuario.setId(id);
        usuarioRepository.atualizarUsuario(usuario);

        return usuario;
    }

    public void deletarUsuario(Long id) throws SQLException {
        if (!usuarioRepository.existenciaDoUsuarioPorId(id)) {
            throw new RuntimeException("O usuário não foi encontrado!");
        }

        usuarioRepository.deletarUsuario(id);
    }
}
