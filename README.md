# investments

API REST de gerenciamento de carteira de investimentos (Spring Boot + JPA + PostgreSQL).

## Rodar o banco (Docker)

```bash
cd docker
docker compose -f docker-compose-dev.yml up -d
```

## Rodar a aplicação

No IntelliJ:
- Abrir a pasta `investments` como projeto Maven
- Rodar a classe `br.edu.ufop.web.investments.InvestmentsApplication`

Por terminal:

```bash
mvn spring-boot:run
```

## Testar endpoints

Use o arquivo `investments.rest`.

