package com.baozistore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/produtos")

public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    
    @GetMapping
    public List<Produto> listar(){
        return repository.findAll();
    }
    
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
    return repository.findById(id).orElse(null);
    }

     @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        return repository.save(produto);
    }  
    
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
    System.out.println("DELETE recebido. ID = " + id);
    repository.deleteById(id);
    }
}
