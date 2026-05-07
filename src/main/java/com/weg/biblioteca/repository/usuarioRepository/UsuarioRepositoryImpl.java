package com.weg.biblioteca.repository.usuarioRepository;

import com.weg.biblioteca.infrastructure.ConnectionFactory;
import com.weg.biblioteca.model.Usuario;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    public Usuario cadastrarUsuario(Usuario usuario) throws SQLException {
        String sql = """
                INSERT INTO usuario
                (nome, email)
                VALUES (?, ?);
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                usuario.setId(rs.getLong(1));

                return usuario;
            }
        }
        throw new RuntimeException("Erro ao cadastrar usuário no sistema!");
    }

    public List<Usuario> buscarTodosOsUsuarios() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String query = """
                SELECT  id
                        ,nome
                        ,email
                FROM usuario;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                var usuario = new Usuario(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("email")
                );

                usuarios.add(usuario);
            }
        }
        return usuarios;
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id) throws SQLException {
        String query = """
                SELECT   nome
                        ,email
                FROM usuario
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                var usuario = new Usuario(
                        id,
                        rs.getString("nome"),
                        rs.getString("email")
                );

                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    public boolean existenciaDoUsuarioPorId(Long id) throws SQLException {
        String query = """
                SELECT COUNT(0) AS resultado
                FROM usuario
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int resultado = rs.getInt("resultado");
                if (resultado == 1) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        throw new RuntimeException("Erro ao descobrir se usuário existe!");
    }

    public void atualizarUsuario(Usuario usuario) throws SQLException {
        String sql = """
                UPDATE usuario
                SET nome = ?, email = ?
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setLong(3, usuario.getId());

            stmt.executeUpdate();
        }
    }

    public void deletarUsuario(Long id) throws SQLException {
        String sql = """
                DELETE FROM usuario
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            stmt.executeUpdate();
        }
    }
}
