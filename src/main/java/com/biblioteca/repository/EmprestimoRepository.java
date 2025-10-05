package com.biblioteca.repository;

import com.biblioteca.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    @Query("SELECT e FROM Emprestimo e WHERE e.dataDevolucaoEfetiva IS NULL")
    List<Emprestimo> findEmprestimosAtivos();

    List<Emprestimo> findByUsuarioId(Long usuarioId);
}