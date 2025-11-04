package com.prova.prova.service;

import com.prova.prova.mapper.PessoaMapper;
import com.prova.prova.model.Pessoa;
import com.prova.prova.repository.PessoaDbMySQLRepository;
import com.prova.prova.repository.PessoaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    private final PessoaRepository repository;
    private final PessoaMapper mapper;

    public PessoaService(PessoaRepository repository, PessoaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Pessoa criarPessoa(Pessoa pessoa) {

        if (pessoa == null){
            throw new RuntimeException("Pessoa não encontrada");
        }

        PessoaDbMySQLRepository entity = mapper.toEntity(pessoa);
        return mapper.toDomain(repository.save(entity));
    }

    public Optional<Pessoa> buscarPessoa(Long id) {
        if (id == null){
            throw new RuntimeException("Id está vazio");
        }

        return repository.findById(id)
                .map(mapper::toDomain);
    }

    public List<Pessoa> listaPessoas() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    public Pessoa atualizarPessoa(Long id, Pessoa pessoaAtualizada) {

        PessoaDbMySQLRepository entityExistente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com id: " + id));

        entityExistente.setName(pessoaAtualizada.getName());
        entityExistente.setEmail(pessoaAtualizada.getEmail());
        return mapper.toDomain(repository.save(entityExistente));
    }


    public void excluirPessoa(Long id) {
        PessoaDbMySQLRepository entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pessoa não encontrada com id: " + id));
        repository.delete(entity);
    }
}
