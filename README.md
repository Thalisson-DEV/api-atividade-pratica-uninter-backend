# Baozi Store API

API REST para controle de clientes, produtos e pedidos da Baozi Store, uma loja de pãozinho chinês.

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

## Execução

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicação é executada em `http://localhost:8081`.

O console H2 está disponível em `http://localhost:8081/h2-console`.

| Campo | Valor |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:baozistore` |
| Usuário | `sa` |
| Senha | *(vazia)* |

## Estrutura

```text
src/main/java/com/thalisson/bazzistore/
├── model/        Entidades JPA
├── repository/   Repositórios Spring Data JPA
└── controller/   Endpoints REST
```

## Entidades

| Entidade | Campos |
| --- | --- |
| Cliente | `id`, `nome`, `clienteDesde` |
| Produto | `id`, `nome`, `preco`, `estoque` |
| Pedido | `id`, `cliente`, `produto`, `quantidade` |

## Endpoints

| Método | Endpoint | Descrição |
| --- | --- | --- |
| POST | `/api/clientes` | Cadastra um cliente. |
| GET | `/api/clientes` | Lista clientes. |
| GET | `/api/clientes/{id}` | Consulta cliente por ID. |
| DELETE | `/api/clientes/{id}` | Exclui cliente. |
| POST | `/api/produtos` | Cadastra um produto. |
| GET | `/api/produtos` | Lista produtos. |
| GET | `/api/produtos/{id}` | Consulta produto por ID. |
| DELETE | `/api/produtos/{id}` | Exclui produto. |
| POST | `/api/pedidos` | Registra um pedido. |
| GET | `/api/pedidos` | Lista pedidos. |
| GET | `/api/pedidos/{id}` | Consulta pedido por ID. |
| DELETE | `/api/pedidos/{id}` | Exclui pedido. |

## Exemplos de requisição

### Cliente

```json
{
  "nome": "THALISSON NASCIMENTO4654172",
  "clienteDesde": "2026-08-24"
}
```

### Produto

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.50,
  "estoque": true
}
```

### Pedido

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```
