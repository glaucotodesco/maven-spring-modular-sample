package com.example.pagamentos;

import com.example.clientes.Cliente;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pagamento {
    private Long id;
    private Cliente cliente;
    private BigDecimal valor;
    private String status;
    private LocalDateTime dataHora;
    
    public Pagamento() {}
    
    public Pagamento(Cliente cliente, BigDecimal valor) {
        this.cliente = cliente;
        this.valor = valor;
        this.status = "PENDENTE";
        this.dataHora = LocalDateTime.now();
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}