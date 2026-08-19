# Baozi Store

API REST desenvolvida para gerenciamento de uma loja fictícia de produtos da culinária oriental.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## Entidades

A API possui três entidades principais:

- Cliente
- Produto
- Pedido

## Endpoints

### Clientes

- GET `/clientes` — lista os clientes
- GET `/clientes/{id}` — busca um cliente pelo ID
- POST `/clientes` — cadastra um cliente
- DELETE `/clientes/{id}` — exclui um cliente

### Produtos

- GET `/produtos` — lista os produtos
- GET `/produtos/{id}` — busca um produto pelo ID
- POST `/produtos` — cadastra um produto
- DELETE `/produtos/{id}` — exclui um produto

### Pedidos

- GET `/pedidos` — lista os pedidos
- GET `/pedidos/{id}` — busca um pedido pelo ID
- POST `/pedidos` — cadastra um pedido
- DELETE `/pedidos/{id}` — exclui um pedido

## Banco de dados

O projeto utiliza MySQL para armazenamento dos dados.

## Testes

Os endpoints da API foram testados utilizando o Postman.
