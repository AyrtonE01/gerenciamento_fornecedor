package com.fornecedor.fornecedor.controller;

import com.fornecedor.fornecedor.entity.FornecedorEntity;
import com.fornecedor.fornecedor.service.FornecedorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorService service;

    public FornecedorController(FornecedorService service) {
        this.service = service;
    }

    @PostMapping
    public FornecedorEntity criar(@RequestBody FornecedorEntity fornecedor) {
        return service.salvar(fornecedor);
    }

    @GetMapping
    public List<FornecedorEntity> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<FornecedorEntity> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}