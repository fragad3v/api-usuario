# 🚀 API de Usuários - Spring Boot

API REST desenvolvida com Java e Spring Boot para gerenciamento de usuários (CRUD completo).

---

## 🧠 Sobre o projeto

Este projeto foi desenvolvido com foco em boas práticas de backend, utilizando:

- Separação em camadas (Controller, Service, Repository)
- Uso de DTO para entrada e saída de dados
- Integração com banco de dados PostgreSQL
- API REST completa

---

## 🛠️ Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Hibernate

---

## 📦 Funcionalidades

- ✅ Criar usuário
- ✅ Listar usuários
- ✅ Atualizar usuário
- ✅ Deletar usuário

---

## 📁 Estrutura do projeto

```bash
src/main/java/com/lucasdev/api_usuario/
├── controller
├── service
├── repository
├── model
├── dto
```

---

## 🔗 Endpoints

### 📌 Criar usuário
```http
POST /usuario
```

Body:
```json
{
  "nome": "Lucas",
  "email": "lucas@email.com"
}
```

---

### 📌 Listar usuários
```http
GET /usuario
```

---

### 📌 Atualizar usuário
```http
PUT /usuario/{id}
```

---

### 📌 Deletar usuário
```http
DELETE /usuario/{id}
```

---

## ⚙️ Configuração do banco

No arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:8832/api_usuario
spring.datasource.username=postgres
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Como executar

### Clonar repositório

```bash
git clone https://github.com/fragad3v/api-usuario.git
```

### Executar aplicação

Rodar a classe:

```bash
ApiUsuarioApplication
```

---

## 🧪 Testes

A API pode ser testada utilizando:
- Postman
- Insomnia

---

## 👨‍💻 Autor

Desenvolvido por Lucas 🚀

Estudante de Análise e Desenvolvimento de Sistemas com foco em Backend Java.
