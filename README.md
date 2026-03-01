# Catalogo-API

Projeto de API desenvolvido em **Spring Boot** com **MySQL**, voltado para catalogar produtos e servir como base para aplicações web.

---

## Tecnologias utilizadas

- Java 21  
- Spring Boot 4.0.3  
- Spring JDBC  
- MySQL 8.1  
- SpringDoc OpenAPI  
- Maven  

---

## Pré-requisitos

Antes de rodar o projeto, você precisa ter:

1. [Java 21](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html) instalado  
2. [Maven](https://maven.apache.org/install.html) instalado  
3. [MySQL](https://dev.mysql.com/downloads/mysql/) rodando localmente ou remotamente  

---

## Configuração do banco de dados

1. Crie o banco de dados `catalogobd`:

```sql
CREATE DATABASE catalogobd;

Configure o arquivo application.properties:

spring.application.name=catalogo-api
spring.datasource.url=jdbc:mysql://localhost:3306/catalogobd
spring.datasource.username=seu user
spring.datasource.password=sua senha
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.session.jdbc.initialize-schema=never

Ajuste username e password conforme seu ambiente MySQL.

Rodando o projeto

Clone o repositório:

git clone <URL_DO_REPOSITORIO>
cd catalogo-api

Compile o projeto com Maven:

mvn clean install

Rode a aplicação:

mvn spring-boot:run

Acesse a API:

URL base: http://localhost:8080

Documentação OpenAPI (Swagger UI): http://localhost:8080/swagger-ui/index.html
