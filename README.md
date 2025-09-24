---

````
# 🛡️ Authentication API

![Java](https://img.shields.io/badge/Java-OpenJDK-%23ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/Spring-Framework-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Postgres](https://img.shields.io/badge/Postgres-DB-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Token-black?style=for-the-badge&logo=JSON%20web%20tokens)


**Este projeto é uma API de autenticação e autorização construída com Java + Spring Boot, Flyway para migrações e PostgreSQL como banco de dados.**  
A API demonstra o uso de Spring Security + JWT para controle de acesso (roles: `USER`, `ADMIN`).


## 📌 Visão Geral

A **Authentication API** fornece endpoints para registro, login e controle de recursos protegidos por roles. Foi criada como material didático e também como base para projetos reais que precisem de autenticação JWT.

---

## 🛠️ Tecnologias

- **Java** (OpenJDK)  
- **Spring Boot** (Web, Security)  
- **Spring Data JPA**  
- **Flyway** (migrações de BD)  
- **PostgreSQL**  
- **JWT** (JSON Web Tokens)

---

## ⚙️ Pré-requisitos

- Java 17+ (ou versão compatível com o projeto)  
- Maven (ou wrapper `./mvnw`)  
- PostgreSQL instalado e rodando

---

## 🔧 Instalação

1. Clone o repositório:

```bash
git clone https://github.com/gilson-leonel01/auth-api.git
cd auth-api
````

2. Instale dependências e construa o projeto (Maven):

```bash
mvn clean install
```

---

## 🔐 Configuração

Crie um arquivo `application.properties` (ou `application.yml`) em `src/main/resources` ou configure variáveis de ambiente. Exemplo mínimo em `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/authdb
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=none

# Flyway
spring.flyway.enabled=true
spring.flyway.baseline-on-migrate=true

# JWT (exemplo)
app.jwtSecret=troque_esta_chave_por_uma_forte
app.jwtExpirationMs=3600000
```

> Recomendo usar variáveis de ambiente/secret manager em produção em vez de manter segredos no repositório.

---

## 🚀 Executando o Projeto

1. Certifique-se que o PostgreSQL está rodando e o banco (`authdb`) esteja criado.
2. Rode as migrações (Flyway executa automaticamente ao subir a aplicação, se configurado).
3. Inicie a aplicação:

```bash
mvn spring-boot:run
```

A API ficará disponível em: `http://localhost:8080` (porta padrão — confirme no `application.properties`)

---

## 📫 Endpoints da API

Principais endpoints (resumo):

```
GET  /product          - Recuperar lista de produtos (usuários autenticados)
POST /product          - Criar novo produto (ADMIN)
POST /auth/login       - Login (retorna JWT)
POST /auth/register    - Registrar novo usuário
```

Exemplos de uso (curl):

* Registrar:

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"senha123","role":"USER"}'
```

* Login:

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"senha123"}'
```

* Acessar endpoint protegido (substitua `<TOKEN>`):

```bash
curl -H "Authorization: Bearer <TOKEN>" http://localhost:8080/product
```

---

## 🔐 Autenticação & Roles

A API usa **Spring Security + JWT**. Roles disponíveis:

* `USER` — usuário padrão, acesso a endpoints autenticados.
* `ADMIN` — privilégios administrativos (ex.: criar produtos).

Fluxo resumido:

1. Usuário faz `POST /auth/login` com credenciais.
2. API retorna **Bearer token (JWT)**.
3. Cliente envia o token no header `Authorization: Bearer <token>` para acessar endpoints protegidos.

---

## 🗄️ Banco de Dados & Migrações

* O projeto usa **PostgreSQL**.
* Migrações são gerenciadas com **Flyway** (scripts SQL em `src/main/resources/db/migration`).
* Na primeira execução, Flyway aplica as migrations automaticamente (se configurado).

---

## 🤝 Contribuição

Contribuições são bem-vindas! Para contribuir:

1. Fork o repositório.
2. Crie uma branch: `git checkout -b feature/minha-feature`.
3. Faça commits claros: `git commit -m "feat: adicionar XYZ"`.
4. Envie um Pull Request.

Siga convenções de commits (ex.: [Conventional Commits](https://www.conventionalcommits.org/)) e escreva testes quando aplicável.

---

Desenvolvido com 💙 por [G!](https://github.com/gilson-leonel01)
