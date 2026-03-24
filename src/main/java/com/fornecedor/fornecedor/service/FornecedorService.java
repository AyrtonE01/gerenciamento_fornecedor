package com.fornecedor.fornecedor.service;

import com.fornecedor.fornecedor.entity.FornecedorEntity;
import com.fornecedor.fornecedor.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {

    private final FornecedorRepository repository;

    public FornecedorService(FornecedorRepository repository) {
        this.repository = repository;
    }

    public FornecedorEntity salvar(FornecedorEntity fornecedor) {
        return repository.save(fornecedor);
    }

    public List<FornecedorEntity> listarTodos() {
        return repository.findAll();
    }

    public Optional<FornecedorEntity> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}