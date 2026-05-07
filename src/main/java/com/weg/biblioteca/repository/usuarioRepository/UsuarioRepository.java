package com.weg.biblioteca.repository.usuarioRepository;

import com.weg.biblioteca.model.Usuario;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {

    Usuario cadastrarUsuario(Usuario usuario) throws SQLException;

    List<Usuario> buscarTodosOsUsuarios() throws SQLException;

    Optional<Usuario> buscarUsuarioPorId(Long id) throws SQLException;

    boolean existenciaDoUsuarioPorId(Long id) throws SQLException;

    void atualizarUsuario(Usuario usuario) throws SQLException;

    void deletarUsuario(Long id) throws SQLException;

}
