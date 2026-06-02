# TCC Java - Rede Social API

API RESTful de rede social desenvolvida com Java e Spring Boot, permitindo autenticação JWT, sistema de amizade, feed social, curtidas, comentários e gerenciamento de perfis.


## Tecnologias

- Java 21
- Spring Boot 3
- Spring Security
- JWT
- PostgreSQL
- Docker
- Swagger/OpenAPI
- JUnit 5
- Mockito
- Maven

## Funcionalidades

- Cadastro de usuários
- Login com JWT
- Feed social
- Curtidas
- Comentários
- Sistema de amizade
- Dashboard
- Perfil de usuário
- Busca de usuários
- ACL público/privado

## Arquitetura

O projeto segue arquitetura em camadas:

- Controller
- Service
- Repository
- DTO
- Security
- Entity

## Executando com Docker

```bash
docker compose up --build


---

# Swagger

http://localhost:8080/swagger-ui/index.html


## Estrutura do Projeto

src/main/java
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── config
└── exception

## Testes

O projeto possui testes unitários utilizando:
- JUnit 5
- Mockito

## Autor

Gustavo Santos