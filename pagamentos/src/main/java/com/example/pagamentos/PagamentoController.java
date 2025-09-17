package com.example.pagamentos;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoController {
    
    private List<Pagamento> pagamentos = new ArrayList<>();
    private Long nextId = 1L;
    
    @GetMapping
    public List<Pagamento> listarPagamentos() {
        return pagamentos;
    }
    
    @PostMapping
    public Pagamento processarPagamento(@RequestBody Pagamento pagamento) {
        pagamento.setId(nextId++);
        pagamento.setStatus("PROCESSADO");
        pagamentos.add(pagamento);
        return pagamento;
    }
    
    @GetMapping("/{id}")
    public Pagamento buscarPagamento(@PathVariable Long id) {
        return pagamentos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}