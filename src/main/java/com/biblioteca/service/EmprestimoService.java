package com.biblioteca.service;

import com.biblioteca.model.Emprestimo;
import com.biblioteca.model.Livro;
import com.biblioteca.model.StatusLivro;
import com.biblioteca.repository.EmprestimoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroService livroService;

    @Autowired
    private UsuarioService usuarioService;

    public List<Emprestimo> findAll() {
        return emprestimoRepository.findAll();
    }

    public Optional<Emprestimo> findById(Long id) {
        return emprestimoRepository.findById(id);
    }

    public Emprestimo save(Emprestimo emprestimo) {
        Livro livro = emprestimo.getLivro();
        livro.setStatus(StatusLivro.EMPRESTADO);
        livroService.save(livro);

        return emprestimoRepository.save(emprestimo);
    }

    public List<Emprestimo> findEmprestimosAtivos() {
        return emprestimoRepository.findEmprestimosAtivos();
    }

    public void devolverLivro(Long emprestimoId) {
        Optional<Emprestimo> emprestimoOpt = emprestimoRepository.findById(emprestimoId);
        if (emprestimoOpt.isPresent()) {
            Emprestimo emprestimo = emprestimoOpt.get();
            emprestimo.setDataDevolucaoEfetiva(LocalDate.now());

            Livro livro = emprestimo.getLivro();
            livro.setStatus(StatusLivro.DISPONIVEL);
            livroService.save(livro);

            emprestimoRepository.save(emprestimo);
        }
    }

    public boolean livroEstaEmprestado(Long livroId) {
        List<Emprestimo> emprestimosAtivos = findEmprestimosAtivos();
        return emprestimosAtivos.stream()
                .anyMatch(e -> e.getLivro().getId().equals(livroId));
    }

}