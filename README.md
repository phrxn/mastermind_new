# Mastermind

Este projeto consiste no desenvolvimento de uma aplicação web do jogo clássico Mastermind.
O objetivo foi construir uma solução full-stack completa, partindo do zero, com foco em boas práticas e em uma experiência funcional para o usuário na interface web.

O projeto foi dividido em 3 partes:

- Infraestrutura
  - Banco de dados MariaDB
- Frontend
  - Website desenvolvido usando Angular 19
- Backend
  - API RESTful desenvolvida usando Spring Boot

Para entender o que cada parte faz e ver exemplos, acesse as pastas correspondentes a cada módulo.

## Requisitos para execução

### A) Usando Docker (recomendado)

Esta é a opção mais recomendada, pois foram criadas imagens (Dockerfiles) para todas as partes da solução, facilitando a execução.
A versão do Docker utilizada foi a 29.3.0.

### B) Sem Docker

Caso você não queira usar Docker, será necessário instalar os seguintes programas:

- Java versão 21
- Maven versão 3.9.9
- Node versão 22.22.0 (necessário devido à versão do Angular CLI)
- npm 10.9.4
- Angular CLI 19.2.22
- Banco de dados MariaDB

> [!NOTE]
> Dentro das pastas de cada parte do projeto há um README.md com instruções detalhadas de instalação.

## Execução usando Docker

1. Após clonar este repositório, preencha as variáveis de ambiente no arquivo `.env`.
   O arquivo contém comentários explicando cada variável.

2. Abra o terminal e execute o comando:

```
docker compose up -d
```

Esse comando iniciará o Docker Compose e montará todo o ambiente.
Ao final, basta acessar as portas configuradas no arquivo `.env`.

Para visualizar o website, acesse a porta definida em `WEBSERVER_HOST_PORT`.

## Execução sem Docker

Para executar sem Docker, será necessário subir cada parte do ambiente manualmente:

1. Em cada pasta do projeto há um tutorial explicando como executar cada módulo.

2. Pasta `infra/database`: contém o banco de dados.

3. Pasta `backend/mastermind`: contém a API backend.

4. Pasta `frontend/mastermind`: contém o frontend da aplicação.

## Docker Schema

![Docker schema](https://raw.githubusercontent.com/phrxn/phrxn/refs/heads/master/mastermind/docker_schema.png)

## Estrutura de Pastas

| Caminho                | Descrição                                                                 |
|------------------------|--------------------------------------------------------------------------|
| backend/mastermind     | Backend da API                                                           |
| frontend/mastermind    | Frontend em Angular                                                      |
| infra/database         | Scripts SQL para criação do banco de dados                               |
| collections            | Collection do Postman para testes da API (ver documentação no backend)   |
| images                 | Imagens do website em funcionamento                                      |
