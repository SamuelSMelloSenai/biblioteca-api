package com.weg.biblioteca.controller;

import com.weg.biblioteca.model.Emprestimo;
import com.weg.biblioteca.model.Livro;
import com.weg.biblioteca.service.EmprestimoService;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping
    public Emprestimo cadastrarEmprestimo(@RequestBody Emprestimo emprestimo) {
        try {
            emprestimoService.cadastrarEmprestimo(emprestimo);
            return emprestimo;
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping
    public List<Emprestimo> buscarTodosOsEmprestimos() {
        try {
            List<Emprestimo> emprestimos = emprestimoService.buscarTodosOsEmprestimos();
            return emprestimos;
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Emprestimo buscarEmprestimoPorId(@PathVariable Long id) {
        try {
            Emprestimo emprestimo = emprestimoService.buscarEmprestimoPorId(id);
            return emprestimo;
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Emprestimo atualizarEmprestimoData(@PathVariable Long id, @RequestBody Emprestimo emprestimo) {
        try {
            emprestimoService.atualizarEmprestimoData(id, emprestimo);
            return emprestimo;
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void deletarEmprestimo(@PathVariable Long id){
        try {
            emprestimoService.deletarEmprestimo(id);
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @PutMapping("/{id}/devolucao")
    public Emprestimo devolucao (@PathVariable Long id, @RequestBody Emprestimo emprestimo) {
        try {
            emprestimoService.atualizarEmprestimoData(id, emprestimo);
            return emprestimo;
        } catch (SQLException | RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
