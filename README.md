# Workshop: Do Zero à API: Sua Primeira Aplicação com Spring Boot

Este repositório contém o código-fonte desenvolvido durante o workshop "Do Zero à API: Sua Primeira Aplicação com Spring Boot".

O projeto é uma API REST simples para gerenciar Ninjas, construída com Java 21 e Spring Boot 3.54

## Funcionalidades

- CRUD completo para a entidade `Ninja`.
- Arquitetura em camadas (`Controller`, `Service`, `Repository`).
- Persistência de dados com Spring Data JPA e banco de dados em memória H2.
- Consumo de uma API externa (ViaCEP) para enriquecer os dados.

## Pré-requisitos

- Java JDK 21 ou superior
- Apache Maven 3.6.3 ou superior

## Como Executar o Projeto

1.  Clone este repositório:
    ```bash
    git clone https://github.com/AndrePaulino/api-do-zero.git
    cd api-do-zero
    ```

2.  Execute a aplicação usando o Maven Wrapper:
    ```bash
    ./mvnw spring-boot:run
    ```

A aplicação estará disponível em `http://localhost:8080`.

## Acessando o Banco de Dados H2

Com a aplicação rodando, você pode acessar o console do banco de dados em memória no seu navegador:

- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:ninjas-db`
- **User Name:** `usuario`
- **Password:** `senha`

## Endpoints da API

Aqui estão os endpoints que você pode testar com o Thunder Client ou similar:

| Verbo  | Rota                  | Descrição                           | Exemplo de Corpo                                  |
| :----- | :-------------------- | :---------------------------------- | :------------------------------------------------------- |
| `GET`  | `/api/ninjas`         | Lista todos os ninjas.              | N/A                                                      |
| `GET`  | `/api/ninjas/{id}`    | Busca um ninja pelo seu ID.         | N/A                                                      |
| `POST` | `/api/ninjas`         | Cria um novo ninja.                 | `{"nome": "Rock Lee", "ranque": "Chunin", "cep": "01001000"}` |