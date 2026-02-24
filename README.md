# fintech

API REST de gerenciamento de carteira de investimentos (Spring Boot + JPA + PostgreSQL).

<br>

### Rodar o banco (Docker)

```bash
docker compose -f docker-compose-dev.yml up -d
```
<br>

### Rodar a aplicação

- Abrir a pasta `investments`
- Rodar a classe `br.edu.ufop.web.investments.InvestmentsApplication`

<br>

### Testar endpoints

Use o arquivo `investments.rest`

<br>

## Arquitetura do Projeto

O projeto segue uma **arquitetura em camadas**, isolando responsabilidades e facilitando manutenção e testes.

```HTTP Request
     ↓
┌──────────────────────────────────┐
│    CONTROLLER                    │  ← Entrada de requisições HTTP
│  (InvestmentController)          │    Define rotas e endpoints
└──────────────────────────────────┘
     ↓
┌──────────────────────────────────┐
│    SERVICE                       │  ← Lógica de negócio principal
│  (InvestmentService)             │    Orquestra use cases e conversões
└──────────────────────────────────┘
     ↓
┌──────────────────────────────────┐
│    DOMAIN + USE CASES            │  ← Regras de negócio puras
│  (InvestmentDomain,              │    Validações independentes
│   CreateInvestmentUseCase)       │    do framework
└──────────────────────────────────┘
     ↓
┌──────────────────────────────────┐
│    REPOSITORY                    │  ← Abstração de persistência
│  (IInvestmentRepository)         │    Spring Data JPA
└──────────────────────────────────┘
     ↓
   PostgreSQL
```

<br>

### Fluxo de uma Requisição (Exemplo: Criar Investimento)
```
1. POST /investments { type, symbol, quantity, ... }
   ↓
2. InvestmentController.create(CreateInvestmentDTO)
   ↓
3. InvestmentService.create()
   ├─ Converter.toInvestmentDomain() → domínio puro
   ├─ CreateInvestmentUseCase.validate() → valida regras
   ├─ Repository.save() → persiste no BD
   └─ Converter.toInvestmentDTO() → retorna ao cliente
   ↓
4. InvestmentDTO com status 200 OK
```

<br>

### Princípios Aplicados

- Separação de responsabilidades - cada camada faz sua parte
- Independência de framework - Domain não conhece Spring
- Reutilização - DTOs e Converters padronizam comunicação
- Testabilidade - Use cases puro = fácil testar
- Manutenibilidade - mudanças isoladas por camada
