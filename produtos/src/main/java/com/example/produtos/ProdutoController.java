package com.example.produtos;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    
    private List<Produto> produtos = new ArrayList<>();
    private Long nextId = 1L;
    
    @GetMapping
    public List<Produto> listarProdutos() {
        return produtos;
    }
    
    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto) {
        produto.setId(nextId++);
        produtos.add(produto);
        return produto;
    }
    
    @GetMapping("/{id}")
    public Produto buscarProduto(@PathVariable Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}