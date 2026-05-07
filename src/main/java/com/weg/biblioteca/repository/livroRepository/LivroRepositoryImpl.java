package com.weg.biblioteca.repository.livroRepository;

import com.weg.biblioteca.infrastructure.ConnectionFactory;
import com.weg.biblioteca.model.Livro;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LivroRepositoryImpl implements LivroRepository {

    public Livro cadastrarLivro(Livro livro) throws SQLException {
        String sql = """
                INSERT INTO livro (titulo, autor, ano_publicacao)
                VALUES (?, ?, ?);
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, livro.getAutor());
            stmt.setString(2, livro.getTitulo());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                livro.setId(rs.getLong(1));

                return livro;
            }
        }
        throw new RuntimeException("Erro ao cadastrar o livro!");
    }

    public List<Livro> buscarTodosOsLivros() throws SQLException {
        List<Livro> livros = new ArrayList<>();
        String query = """
                SELECT  id
                        ,titulo
                        ,autor
                        ,ano_publicacao
                FROM livro;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                var livro = new Livro(
                        rs.getLong("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("ano_publicacao")
                );

                livros.add(livro);
            }

            return livros;
        }
    }

    public Optional<Livro> buscarLivroPorId(Long id) throws SQLException {
        String query = """
                SELECT  titulo
                        ,autor
                        ,ano_publicacao
                FROM livro
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                var livro = new Livro(
                        id,
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("ano_publicacao")
                );

                return Optional.of(livro);
            }

        }
        return Optional.empty();
    }

    public boolean existenciaDoLivroPorId(Long id) throws SQLException {
        String query = """
                SELECT COUNT(0) AS resultado
                FROM livro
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
        throw new RuntimeException("Erro ao descobrir se livro existe!");
    }


    public void atualizarLivro(Livro livro) throws SQLException {
        String sql = """
                UPDATE livro
                SET titulo = ?, autor = ?, ano_publicacao = ?
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.setLong(4, livro.getId());

            stmt.executeUpdate();
        }
     }

    public void deletarLivro(Long id) throws SQLException {
        String sql = """
                DELETE FROM livro
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            stmt.executeUpdate();
        }
    }
}
