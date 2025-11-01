# Autenticação JWT - Java Spring Boot

Este repositório contém uma configuração base para autenticação via **JWT (JSON Web Token)** utilizando **Java + Spring Boot**.  
A estrutura foi projetada para ser **flexível e reutilizável**, podendo ser facilmente adaptada a diferentes APIs.

---

## Tecnologias utilizadas

- **Java**
- **Spring Boot**

---

## Orientações de uso

### 1. Ajuste o `SecurityConfig`
Edite os parâmetros conforme a API que fará uso do JWT.  
No *bean* `SecurityFilterChain`, adicione os endpoints que **não utilizarão autenticação JWT**.

### 2. Configure o `JwtService`
Siga os comentários presentes no arquivo para adaptar a implementação à API que está sendo desenvolvida.  
Os comentários indicam onde e como ajustar o serviço de token de acordo com o fluxo de autenticação.

### 3. Crie um Controller de Teste
Implemente um endpoint `/test` que gere um token JWT a partir de um **DTO de login/autenticação** (dependendo da API).  
Este endpoint é essencial para testes locais e pode ser integrado facilmente a automações de testes **REST API**.

---

## Dica prática

Use o endpoint `/test` para validar rapidamente a geração e decodificação de tokens JWT antes de aplicar a segurança completa na API.

---

## Observações importantes

Todos os arquivos possuem **comentários detalhados** explicando a lógica e as partes configuráveis.  
Baseie-se neles para **personalizar o comportamento da autenticação** conforme as necessidades do seu projeto.

---

## Resumo

Este template serve como ponto de partida para **APIs seguras e escaláveis** com autenticação JWT, seguindo **boas práticas** e garantindo **clareza na configuração**.
