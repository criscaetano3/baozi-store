# 🥟 Baozi Store — API REST

## 📋 Sobre o projeto

O Baozi Store é uma API REST desenvolvida para a
disciplina de Desenvolvimento Web Back-End do
curso de Engenharia de Software da UNINTER.

O projeto tem como objetivo informatizar o
gerenciamento de uma loja fictícia especializada
na venda de pães chineses, permitindo o controle
de clientes, produtos e pedidos.

## 🚀 Tecnologias utilizadas

- Java 17
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Bean Validation
- Postman
- Eclipse IDE
- Git e GitHub
- Ubuntu Linux

## 📁 Estrutura do projeto

```text
src/main/java/com/baozistore/
├── controller/
│   ├── ClienteController.java
│   ├── ProdutoController.java
│   └── PedidoController.java
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
└── BaoziStoreApplication.java
```

## 🗄️ Banco de dados

O sistema utiliza MySQL e possui três entidades:

- Cliente
- Produto
- Pedido

Cada pedido está associado a um cliente e a um
produto, utilizando relacionamentos JPA.

## 🔗 Endpoints da API

### Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente |
| DELETE | /clientes/{id} | Excluir cliente |

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto |
| DELETE | /produtos/{id} | Excluir produto |

### Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /pedidos | Registrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido |
| DELETE | /pedidos/{id} | Excluir pedido |

## ⚙️ Como executar o projeto

### 1. Clonar o repositório

```bash
git clone https://github.com/criscaetano3/baozi-store.git
cd baozi-store
```

### 2. Configurar o MySQL

Crie o banco de dados:

```sql
CREATE DATABASE baozi_store;
```

Crie um usuário chamado baozi_user e conceda
permissões sobre o banco baozi_store.

### 3. Configurar a senha

No terminal Linux, configure a variável de ambiente:

```bash
read -rs -p "Senha do MySQL: " BAOZI_DB_PASSWORD
export BAOZI_DB_PASSWORD
echo
```

### 4. Executar a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em:

http://localhost:8080

## 🧪 Testes

Os 12 endpoints foram testados utilizando o Postman.

Foram realizadas operações de cadastro, listagem,
consulta por ID e exclusão de clientes, produtos
e pedidos.

## 🔒 Validação e segurança

- Validação dos dados recebidos.
- Tratamento de registros inexistentes.
- Integridade referencial.
- Senha do banco protegida por variável de ambiente.
- Utilização de códigos de status HTTP.

## 🎓 Projeto acadêmico

Instituição: UNINTER

Curso: Engenharia de Software

Disciplina: Desenvolvimento Web Back-End

Professora: Luciane Kanashiro

Ano: 2026

## 👩‍💻 Desenvolvido por

Crislaine Caetano

Estudante de Engenharia de Software.