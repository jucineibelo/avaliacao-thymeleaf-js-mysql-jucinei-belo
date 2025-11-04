package com.prova.prova.repository;

import com.prova.prova.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<PessoaDbMySQLRepository, Long> {
}
