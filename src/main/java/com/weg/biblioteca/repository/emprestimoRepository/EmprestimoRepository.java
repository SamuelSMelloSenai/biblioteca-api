package com.weg.biblioteca.repository.emprestimoRepository;

import com.weg.biblioteca.model.Emprestimo;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface EmprestimoRepository {

    Emprestimo cadastrarEmprestimo(Emprestimo emprestimo) throws SQLException;

    List<Emprestimo> buscarTodosOsEmprestimos() throws SQLException;

    Optional<Emprestimo> buscarEmprestimoPorId(Long id) throws SQLException;

    boolean existenciaDoEmprestimoPorId(Long id) throws SQLException;

    void atualizarEmprestimoData(Long id, Emprestimo emprestimo) throws SQLException;

    void deletarEmprestimo(Long id) throws SQLException;

    void devolucao(Long id, Emprestimo emprestimo) throws SQLException;

}
