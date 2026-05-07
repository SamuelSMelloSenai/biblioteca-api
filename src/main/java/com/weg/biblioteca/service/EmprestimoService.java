package com.weg.biblioteca.service;

import com.weg.biblioteca.model.Emprestimo;
import com.weg.biblioteca.repository.emprestimoRepository.EmprestimoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository) {
        this.emprestimoRepository = emprestimoRepository;
    }

    public Emprestimo cadastrarEmprestimo(Emprestimo emprestimo) throws SQLException {
        emprestimoRepository.cadastrarEmprestimo(emprestimo);

        return emprestimo;
    }

    public List<Emprestimo> buscarTodosOsEmprestimos() throws SQLException {
        List<Emprestimo> emprestimos = emprestimoRepository.buscarTodosOsEmprestimos();

        return emprestimos;
    }

    public Emprestimo buscarEmprestimoPorId(Long id) throws SQLException {
        Emprestimo emprestimo = emprestimoRepository.buscarEmprestimoPorId(id).orElseThrow(() -> new RuntimeException("Emprestimo não encontrado!"));

        return emprestimo;
    }

    public Emprestimo atualizarEmprestimoData(Long id, Emprestimo emprestimo) throws SQLException {
        if (!emprestimoRepository.existenciaDoEmprestimoPorId(id)) {
            throw new RuntimeException("Emprestimo não encontrado!");
        }

        emprestimo.setId(id);
        emprestimoRepository.atualizarEmprestimoData(id, emprestimo);

        return emprestimo;
    }

    public void deletarEmprestimo(Long id) throws SQLException {
        if (!emprestimoRepository.existenciaDoEmprestimoPorId(id)) {
            throw new RuntimeException("Emprestimo não encontrado!");
        }

        emprestimoRepository.deletarEmprestimo(id);
    }

    public Emprestimo devolucao(Long id, Emprestimo emprestimo) throws SQLException {
        if (!emprestimoRepository.existenciaDoEmprestimoPorId(id)) {
            throw new RuntimeException("Emprestimo não encontrado!");
        }

        emprestimo.setId(id);
        emprestimoRepository.devolucao(id, emprestimo);

        return emprestimo;
    }

}
