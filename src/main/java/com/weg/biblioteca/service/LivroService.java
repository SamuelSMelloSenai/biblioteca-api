package com.weg.biblioteca.service;

import com.weg.biblioteca.model.Livro;
import com.weg.biblioteca.model.Usuario;
import com.weg.biblioteca.repository.livroRepository.LivroRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }


    public Livro cadastrarLivro(Livro livro) throws SQLException {
        livroRepository.cadastrarLivro(livro);

        return livro;
    }

    public List<Livro> buscarTodosOsLivros() throws SQLException {
        List<Livro> livros = livroRepository.buscarTodosOsLivros();

        return livros;
    }

    public Livro buscarLivroPorId(Long id) throws SQLException {
        Livro livro = livroRepository.buscarLivroPorId(id).orElseThrow(() -> new RuntimeException("O livro não foi encontrado!"));

        return livro;
    }

    public Livro atualizarLivro(Long id, Livro livro) throws SQLException {
        if (!livroRepository.existenciaDoLivroPorId(id)) {
            throw new RuntimeException("O livro não foi encontrado!");
        }

        livro.setId(id);
        livroRepository.atualizarLivro(livro);

        return livro;
    }

    public void deletarLivro(Long id) throws SQLException {
        if (!livroRepository.existenciaDoLivroPorId(id)) {
            throw new RuntimeException("O livro não foi encontrado!");
        }

        livroRepository.deletarLivro(id);
    }

}
