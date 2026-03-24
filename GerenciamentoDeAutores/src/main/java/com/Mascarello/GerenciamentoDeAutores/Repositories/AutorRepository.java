package com.Mascarello.GerenciamentoDeAutores.Repositories;

import com.Mascarello.GerenciamentoDeAutores.Models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutorRepository extends JpaRepository<AutorModel, Long> {
}
