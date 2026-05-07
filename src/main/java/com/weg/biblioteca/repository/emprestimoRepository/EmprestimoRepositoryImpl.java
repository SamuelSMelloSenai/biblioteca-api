package com.weg.biblioteca.repository.emprestimoRepository;

import com.weg.biblioteca.infrastructure.ConnectionFactory;
import com.weg.biblioteca.model.Emprestimo;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmprestimoRepositoryImpl implements EmprestimoRepository {

    public Emprestimo cadastrarEmprestimo(Emprestimo emprestimo) throws SQLException {
        String sql = """
                INSERT INTO emprestimo (livro_id, usuario_id, data_emprestimo)
                VALUES (?, ?, ?);
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, emprestimo.getLivroId());
            stmt.setLong(2, emprestimo.getUsuarioId());
            stmt.setDate(3, java.sql.Date.valueOf(emprestimo.getDataEmprestimo()));

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                emprestimo.setId(rs.getLong(1));

                return emprestimo;
            }
        }
        throw new RuntimeException("Erro ao cadastrar usuario!");
    }

    public List<Emprestimo> buscarTodosOsEmprestimos() throws SQLException {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = """
                SELECT  id
                        ,livro_id
                        ,usuario_id
                        ,data_emprestimo
                        ,data_devolucao
                FROM emprestimo;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                var emprestimo = new Emprestimo(
                        rs.getLong("id"),
                        rs.getLong("livro_id"),
                        rs.getLong("usuario_id"),
                        rs.getDate("data_emprestimo") != null ? rs.getDate("data_emprestimo").toLocalDate() : null,
                        rs.getDate("data_devolucao") != null ? rs.getDate("data_devolucao").toLocalDate() : null
                );

                emprestimos.add(emprestimo);
            }
            return emprestimos;
        }
    }

    public Optional<Emprestimo> buscarEmprestimoPorId(Long id) throws SQLException {
        String query = """
                SELECT livro_id
                        ,usuario_id
                        ,data_emprestimo
                        ,data_devolucao
                FROM emprestimo
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                var emprestimo = new Emprestimo(
                        id,
                        rs.getLong("livro_id"),
                        rs.getLong("usuario_id"),
                        rs.getDate("data_emprestimo") != null ? rs.getDate("data_emprestimo").toLocalDate() : null,
                        rs.getDate("data_devolucao") != null ? rs.getDate("data_devolucao").toLocalDate() : null
                );

                return Optional.of(emprestimo);
            }
            return Optional.empty();
        }
    }

    public boolean existenciaDoEmprestimoPorId(Long id) throws SQLException {
        String query = """
                SELECT COUNT(0) AS resultado
                FROM emprestimo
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
        throw new RuntimeException("Erro ao descobrir se emprestimo existe!");
    }

    public void atualizarEmprestimoData(Long id, Emprestimo emprestimo) throws SQLException {
        String sql = """
                UPDATE emprestimo
                SET data_emprestimo = ?
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(emprestimo.getDataEmprestimo()));
            stmt.setLong(2, id);

            stmt.executeUpdate();
        }
    }

    public void deletarEmprestimo(Long id) throws SQLException {
        String sql = """
                DELETE FROM emprestimo
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            int linhasAlteradas = stmt.executeUpdate();

            if (linhasAlteradas <= 0) {
                throw new RuntimeException("Erro ao deletar o emprestimo");
            }
        }
    }

    public void devolucao(Long id, Emprestimo emprestimo) throws SQLException {
        String sql = """
                UPDATE emprestimo
                SET data_devolucao = ?
                WHERE id = ?;
                """;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(emprestimo.getDataDevolucao()));
            stmt.setLong(2, id);

            stmt.executeUpdate();
        }
    }
}
