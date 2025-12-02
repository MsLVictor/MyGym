# MyGym

MyGym é um sistema de gerenciamento de academia simples, desenvolvido em Java. Ele permite o cadastro de alunos, criação de modalidades, matrícula de alunos em modalidades e controle de acesso (check-in).

## Pré-requisitos

Para compilar e executar este projeto, você precisará ter o **JDK (Java Development Kit) versão 11 ou superior** instalado em sua máquina.

## Estrutura do Projeto

O projeto está organizado nos seguintes pacotes:

- `controller`: Responsável por receber as requisições do usuário e interagir com os serviços.
- `enums`: Contém as enumerações utilizadas no projeto (ex: `StatusAluno`).
- `model`: Contém as classes de domínio da aplicação (ex: `Aluno`, `Matricula`).
- `repository`: Responsável pela persistência dos dados em memória.
- `service`: Contém a lógica de negócio da aplicação.
- `MyGymJava`: Contém a classe `Main` que inicia a aplicação.

## Como Compilar e Executar

1.  **Navegue até o diretório `src`:**

    ```bash
    cd /caminho/para/o/projeto/MyGym/src
    ```

2.  **Compile o projeto:**

    ```bash
    javac MyGymJava/Main.java
    ```

3.  **Execute a aplicação:**

    ```bash
    java MyGymJava.Main
    ```

Após a execução, um menu interativo será exibido no console, permitindo que você utilize as funcionalidades do sistema.
