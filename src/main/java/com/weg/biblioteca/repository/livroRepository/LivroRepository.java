package com.weg.biblioteca.repository.livroRepository;

import com.weg.biblioteca.model.Livro;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface LivroRepository {

    Livro cadastrarLivro(Livro livro) throws SQLException;

    List<Livro> buscarTodosOsLivros() throws SQLException;

    Optional<Livro> buscarLivroPorId(Long id) throws SQLException;

    boolean existenciaDoLivroPorId(Long id) throws SQLException;

    void atualizarLivro(Livro livro) throws SQLException;

    void deletarLivro(Long id) throws SQLException;

}
