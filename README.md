# 💊 Dorgazil — Backend 🤒

> API REST para a **Farmácia Dorgazil** (que existe no meu mundo maravilhoso de ideias 💭), desenvolvida com Spring Boot e boas práticas de desenvolvimento backend!

---

## 📖 Sobre o Projeto

> A **Dorgazil** é uma aplicação fullstack de e-commerce.
>
> Este repositório contém o **backend**: uma API REST com CRUD completo de produtos e categorias, busca por nome e tipo e filtragem por faixa de preço.
>
> Desenvolvido com relacionamento entre entidades, validações e tratamento de erros com ResponseEntity.

---

## ✨ Funcionalidades

**Categorias**
- 📋 Listar todas as categorias
- 🔍 Buscar categoria por ID
- 🔎 Buscar categoria por tipo
- ➕ Cadastrar nova categoria
- ✏️ Atualizar categoria
- 🗑️ Deletar categoria

**Produtos**
- 📋 Listar todos os produtos
- 🔍 Buscar produto por ID
- 🔎 Buscar produto por nome
- 💰 Filtrar produtos por preço maior que X
- 💸 Filtrar produtos por preço menor que X
- ➕ Cadastrar novo produto
- ✏️ Atualizar produto
- 🗑️ Deletar produto

---

## 🛠️ Tecnologias

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

- Spring Boot
- Spring Data JPA + Hibernate
- MySQL
- Maven
- Bean Validation (jakarta.validation)

---

## 🚀 Como Rodar

**Pré-requisitos:** Java 17+, MySQL, Maven

```bash
# Clone o repositório
git clone https://github.com/nadiacaricatto/dorgazil-backend.git

# Entre na pasta
cd dorgazil-backend

# Configure o banco de dados em src/main/resources/application.properties
# (ajuste usuário, senha e nome do banco)

# Rode o projeto
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`

**Principais endpoints:**
- `GET /produtos` — lista todos os produtos
- `GET /categorias` — lista todas as categorias
- `GET /produtos/preco_maior/{preco}` — filtra por preço mínimo
- `GET /produtos/preco_menor/{preco}` — filtra por preço máximo

---

## 🔗 Projeto Relacionado

Este backend foi desenvolvido em conjunto com o frontend da Dorgazil:

👉 [dorgazil-frontend](https://github.com/nadiacaricatto/dorgazil-frontend)

---

## 👩‍💻 Autora

Desenvolvido com ☕ e com ❣️ por **Nádia Caricatto**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/nadiacaricatto/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/nadiacaricatto)

---

*Desenvolvido como projeto final do Bloco 02 do Bootcamp da **Generation Brasil**, com foco em desenvolvimento backend com Spring Boot, JPA e boas práticas de API REST.*
