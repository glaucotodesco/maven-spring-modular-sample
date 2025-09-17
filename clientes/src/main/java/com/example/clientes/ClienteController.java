package com.example.clientes;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    
    private List<Cliente> clientes = new ArrayList<>();
    private Long nextId = 1L;
    
    @GetMapping
    public List<Cliente> listarClientes() {
        return clientes;
    }
    
    @PostMapping
    public Cliente criarCliente(@RequestBody Cliente cliente) {
        cliente.setId(nextId++);
        clientes.add(cliente);
        return cliente;
    }
    
    @GetMapping("/{id}")
    public Cliente buscarCliente(@PathVariable Long id) {
        return clientes.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}