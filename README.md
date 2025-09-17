# Projeto Maven Modular por Funcionalidades

Este é um exemplo de projeto Maven modular organizado por domínios de negócio.

## Estrutura dos Módulos

```
modular2-parent/
├── shared/         # Utilitários e classes compartilhadas
├── clientes/       # Gestão de clientes
├── produtos/       # Gestão de produtos
├── pagamentos/     # Processamento de pagamentos
└── web/           # Controllers e aplicação principal
```

## Dependências entre Módulos

- **shared**: Módulo base com utilitários comuns
- **clientes**: Depende do módulo `shared`
- **produtos**: Depende do módulo `shared`
- **pagamentos**: Depende dos módulos `shared` e `clientes`
- **web**: Depende de todos os módulos funcionais

## Como executar

1. Compilar todos os módulos:
```bash
mvn clean compile
```

2. Executar a aplicação:
```bash
mvn spring-boot:run -pl web
```

## Endpoints por Domínio

### Clientes
- `GET /api/clientes` - Lista clientes
- `POST /api/clientes` - Cria cliente
- `GET /api/clientes/{id}` - Busca cliente

### Produtos
- `GET /api/produtos` - Lista produtos
- `POST /api/produtos` - Cria produto
- `GET /api/produtos/{id}` - Busca produto

### Pagamentos
- `GET /api/pagamentos` - Lista pagamentos
- `POST /api/pagamentos` - Processa pagamento
- `GET /api/pagamentos/{id}` - Busca pagamento

## Vantagens da Modularização Funcional

- **Separação por domínio**: Cada módulo representa uma área de negócio
- **Controllers isolados**: Cada domínio tem seus próprios endpoints
- **Desenvolvimento independente**: Times podem trabalhar em paralelo
- **Reutilização**: Módulos podem ser reutilizados em outros projetos
- **Manutenção**: Mudanças ficam isoladas no domínio específico