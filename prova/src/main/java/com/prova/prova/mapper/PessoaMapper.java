package com.prova.prova.mapper;

import com.prova.prova.model.Pessoa;
import com.prova.prova.repository.PessoaDbMySQLRepository;
import org.springframework.stereotype.Component;

@Component
public class PessoaMapper {

    public PessoaDbMySQLRepository toEntity(Pessoa pessoa) {
        return new PessoaDbMySQLRepository(pessoa.getId(), pessoa.getName(), pessoa.getEmail());
    }

    public Pessoa toDomain(PessoaDbMySQLRepository entity) {
        return new Pessoa(entity.getId(), entity.getName(), entity.getEmail());
    }
}
