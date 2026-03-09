#Sistema de Gerenciamento de Alunos
Este é um projeto Full Stack desenvolvido para o gerenciamento de cadastros de alunos. O sistema utiliza uma arquitetura moderna com o backend em Spring Boot, persistência em MySQL e um frontend reativo em Vanilla JavaScript.

##Funcionalidades
CRUD Completo: Cadastro, listagem, atualização e exclusão de alunos.

Busca em Tempo Real: Filtro dinâmico na tabela de alunos conforme o usuário digita o nome.

Interface Responsiva: Design limpo e moderno utilizando CSS Flexbox.

Persistência de Dados: Integração com banco de dados relacional MySQL.

####Backend
Java 17+

Spring Boot 3.x (Data JPA, Web)

MySQL Connector

Gradle (Gerenciador de dependências)

###Frontend
HTML5 & CSS3

JavaScript (ES6+) utilizando Fetch API para comunicação assíncrona.

##Pré-requisitos
Antes de iniciar, você precisará ter instalado:

Java JDK 17 ou superior.

MySQL Server rodando localmente.

Um navegador moderno.

##Configuração e Execução
1. Banco de Dados
No MySQL, crie o banco de dados conforme configurado no application.properties:

-SQL
CREATE DATABASE backend_db;

2. Executando o Backend
Navegue até a pasta build/libs e execute o arquivo JAR gerado:

-Bash
java -jar demo-0.0.1-SNAPSHOT.jar
O servidor iniciará em http://localhost:8080.

3. Executando o Frontend
Basta abrir o arquivo index.html em qualquer navegador.