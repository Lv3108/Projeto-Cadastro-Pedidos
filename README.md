# Projeto Cadastro de pedidos

**É uma API REST desenvolvida com Java e Spring Boot para o gerenciamento de usuários, pedidos, clientes, etc.**

## Tecnologias

- Java
- Spring Boot
- Spring Security
- JWT
- JPA / Hibernate
- Postgres
- Swagger
- Maven

## Funcionalidades

- Cadastro de usuários
- Autenticação com JWT
- Controle de acesso por roles
- Cadastro e Clientes
- Cadastro de produtos
- Gerenciamento de pedidos
- API REST
- Documentação com Swagger

## Métodos

| Método | EndPoints | Descrição |
| :----- | :-------- | :-------- |
| POST | /pedido | Cadastrar pedido |
| DELETE | /pedido | Deletar todos os pedidos |
| DELETE | /pedido/{id} | Deletar por ID |
| GET | /pedido | Buscar todos do pedidos |
| GET | /pedido/{id} | Buscar pedidos por ID |
| PUT | /livro/{id_pedido}/{id_client} | Adiciona pedido por ID para um client |
| PATCH | /livro/{id}/ | Altera o status do pedido para true |

## Autor
Lucas Vinícius Mette


