# Delivery System

API REST para gerenciamento de pizzas, bebidas e pedidos de uma aplicação de delivery, baseado em um desafio realizado por um BootCamp da DIO.

O projeto usa Java, Spring Boot, Spring Data JPA, H2 e Spring Cloud OpenFeign para consultar endereços pelo ViaCEP.

## Requisitos

- JDK 27, conforme declarado no `pom.xml`.
- Acesso à internet na primeira execução para o Maven baixar as dependências e para consultar o ViaCEP ao criar ou atualizar pedidos.

## Execução

No Windows, na raiz do projeto:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

Obs.: por padrão, a API fica disponível em `http://localhost:8080`.

## Banco de dados

O projeto utiliza H2 como banco em memória, ou seja, não há credenciais no servidor de banco configurados em `application.properties`, já que o Spring Boot usa a configuração padrão para o H2 embarcado. 

Obs.: os dados são temporários e serão perdidos quando a aplicação for encerrada.

## Endpoints

| Recurso | Método | Caminho | Descrição |
| --- | --- | --- | --- |
| Pizzas | GET | `/pizzas` | Lista pizzas |
| Pizzas | GET | `/pizzas/{id}` | Busca uma pizza |
| Pizzas | POST | `/pizzas` | Cria uma pizza |
| Pizzas | PUT | `/pizzas/{id}` | Atualiza uma pizza |
| Pizzas | DELETE | `/pizzas/{id}` | Exclui uma pizza |
| Bebidas | GET | `/drinks` | Lista bebidas |
| Bebidas | GET | `/drinks/{id}` | Busca uma bebida |
| Bebidas | POST | `/drinks` | Cria uma bebida |
| Bebidas | PUT | `/drinks/{id}` | Atualiza uma bebida |
| Bebidas | DELETE | `/drinks/{id}` | Exclui uma bebida |
| Pedidos | GET | `/orders` | Lista pedidos |
| Pedidos | GET | `/orders/{id}` | Busca um pedido |
| Pedidos | POST | `/orders` | Cria um pedido |
| Pedidos | PUT | `/orders/{id}` | Atualiza um pedido |
| Pedidos | DELETE | `/orders/{id}` | Exclui um pedido |

Os endpoints de criação retornam HTTP `201 Created`; leituras e atualizações retornam HTTP `200 OK`. 

A aplicação também inclui documentação OpenAPI, normalmente disponível em `/swagger-ui/index.html` e `/v3/api-docs`.

## Exemplos de requisição

### Criar pizza

`POST /pizzas`

```json
{
  "flavor": "MOZZARELLA",
  "crust": "CHEDDAR",
  "size": "LARGE"
}
```

Valores disponíveis:

- `flavor`: `MOZZARELLA`, `CHICKEN_WITH_CREAM_CHEESE`, `PORTUGUESE`, `CALABRESA`, `BACON`, `TUNA`, `CHOCOLATE`, `STRAWBERRY`.
- `crust`: `NONE`, `CHEDDAR`, `CATUPIRY`, `CHOCOLATE`.
- `size`: `SMALL`, `MEDIUM`, `LARGE`.

### Criar bebida

`POST /drinks`

```json
{
  "size": "BOTTLE_2L",
  "type": "ZERO"
}
```

Valores disponíveis: `size` aceita `CAN`, `BOTTLE_600ML`, `BOTTLE_2L`; `type` aceita `NORMAL` ou `ZERO`.

### Criar pedido

`POST /orders`

```json
{
  "name": "Ana Silva",
  "cep": "01001000",
  "pizzasIds": [1],
  "drinksIds": [1]
}
```

Crie as pizzas e bebidas antes do pedido e substitua os IDs pelos valores retornados pela API. 
O endereço é consultado no ViaCEP usando o CEP enviado.

## Collection do Postman

Importe [`delivery-system.postman_collection.json`](delivery-system.postman_collection.json) no Postman. A collection contém exemplos para todos os endpoints e usa `http://localhost:8080` como `baseUrl`. Os IDs de exemplo começam em `1`; ajuste-os conforme os registros existentes.

## Tratamento de erros

O handler global converte `ResourceNotFoundException` em HTTP `404 Not Found`, com corpo neste formato:

```json
{
  "status": 404,
  "message": "Recurso não encontrado"
}
```

## Estrutura do projeto

```text
src/main/java/io/github/hemrycky/delivery_system/
├── controller/   # Endpoints REST
├── dto/           # Dados de entrada da API
├── entity/        # Entidades JPA
├── enums/         # Valores de domínio
├── exception/     # Exceções e resposta de erro
├── repository/    # Persistência com Spring Data JPA
└── service/       # Regras de negócio e integração ViaCEP
```

## Tecnologias

- Java 27
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- H2
- Spring Cloud OpenFeign
- Springdoc OpenAPI
- Maven Wrapper