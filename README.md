

# Student & Payment Management API

Uma API RESTful desenvolvida em Java com Spring Boot para gerenciar o cadastro de alunos e seus respectivos pagamentos.

## 🚀 Sobre o Projeto

Este projeto consiste em uma API para realizar operações básicas de cadastro, consulta, atualização e exclusão (CRUD) de alunos e pagamentos. É uma solução ideal para pequenas instituições de ensino, cursos ou escolinhas que precisam de um sistema simples para controle financeiro e de matrículas.

-----

## 🛠️ Tecnologias Utilizadas

As seguintes tecnologias e ferramentas foram usadas na construção do projeto:

  * **Java 21**
  * **Spring Boot**
  * **Spring Data JPA**: Para persistência de dados.
  * **Spring Web**: Para criação de endpoints REST.
  * **Maven**: Gerenciador de dependências.
  * **H2 Database**: Banco de dados em memória para ambiente de desenvolvimento/teste.
  * **Lombok**: Para reduzir código boilerplate (getters, setters, construtores).
  * **Bean Validation**: Para validação dos dados de entrada.

-----

## ✨ Funcionalidades

  * ✅ **Gerenciamento de Alunos**:
      * Cadastrar novo aluno
      * Buscar aluno por ID
      * Listar todos os alunos
      * Atualizar dados de um aluno
      * Excluir um aluno
  * ✅ **Gerenciamento de Pagamentos**:
      * Registrar um novo pagamento para um aluno
      * Consultar pagamentos
      * Atualizar status de um pagamento

-----

## ⚙️ Como Executar o Projeto

Siga os passos abaixo para rodar o projeto em seu ambiente local.

### Pré-requisitos

Antes de começar, você vai precisar ter instalado em sua máquina:

  * [JDK](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html) (versão 21 ou superior)
  * [Maven](https://maven.apache.org/download.cgi) (versão 3.8 ou superior)
  * Um editor de código de sua preferência (Ex: VSCode, IntelliJ)

### Rodando a Aplicação

1.  **Clone o repositório:**

    ```bash
    git clone https://seurepositorio.com/projeto.git
    ```

2.  **Navegue até o diretório do projeto:**

    ```bash
    cd nome-do-projeto
    ```

3.  **Execute o comando para iniciar a aplicação:**

    ```bash
    mvn spring-boot:run
    ```

4.  Pronto\! A API estará rodando em `http://localhost:8080`.

-----

## 🗄️ Banco de Dados

O projeto está configurado para usar o banco de dados em memória **H2 Database**.

  * **URL do console H2:** `http://localhost:8080/h2-console`
  * **JDBC URL:** `jdbc:h2:mem:testdb`
  * **Username:** `sa`
  * **Password:** (deixe em branco)

-----

## 🌐 Endpoints da API

Aqui estão os principais endpoints disponíveis na API.

#### Alunos (`/api/alunos`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| **GET** | `/` | Retorna uma lista com todos os alunos. |
| **GET** | `/{id}` | Busca um aluno específico pelo seu ID. |
| **POST** | `/` | Cria um novo aluno. |
| **PUT** | `/{id}` | Atualiza os dados de um aluno existente. |
| **DELETE** | `/{id}` | Remove um aluno do sistema. |

#### Pagamentos (`/api/pagamentos`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| **POST** | `/` | Registra um novo pagamento para um aluno. |
| **GET** | `/aluno/{alunoId}` | Lista todos os pagamentos de um aluno específico. |

-----
