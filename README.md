# API de Gerenciamento de Produtos

API REST de CRUD para produtos, feita com Java 21, Spring Boot, Spring Data JPA e banco H2 em memória. A estrutura separa Controller, Service, Repository e entidade.

> O H2 em memória é simples e rápido para desenvolvimento e demonstração local. Os dados são temporários e são apagados quando a aplicação é encerrada; não é indicado para persistência em produção.

## Requisitos

- Java 21
- Maven 3.6.3 ou superior

## Executar

Na raiz do projeto:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

A interface web para gerenciar os produtos fica em `http://localhost:8080/`.

## Endpoints

| Método | Caminho | Descrição | Resposta |
|---|---|---|---|
| POST | `/produtos` | Cadastra um produto | `201 Created` |
| GET | `/produtos` | Lista os produtos | `200 OK` |
| GET | `/produtos/{id}` | Busca um produto | `200 OK` ou `404 Not Found` |
| PUT | `/produtos/{id}` | Atualiza um produto | `200 OK` ou `404 Not Found` |
| DELETE | `/produtos/{id}` | Exclui um produto | `204 No Content` ou `404 Not Found` |

Exemplo de corpo para POST e PUT:

```json
{
  "nome": "Caderno",
  "preco": 19.90,
  "quantidade": 5
}
```

O nome é obrigatório e limitado a 120 caracteres, o preço deve ser maior que zero e a quantidade deve ser zero ou maior. Erros de validação retornam `400 Bad Request` com uma mensagem e os campos inválidos em JSON.

## Documentação e banco

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Console H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:produtosdb`
- Usuário: `sa`
- Senha: deixe em branco

## Testes

```bash
mvn test
```
