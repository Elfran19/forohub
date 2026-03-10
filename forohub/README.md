# ForoHub API

API REST desarrollada con Spring Boot para la gestión de tópicos de un foro.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT
- MySQL
- Maven

## Funcionalidades

- Crear tópico
- Listar tópicos
- Buscar tópico por ID
- Actualizar tópico
- Eliminar tópico
- Autenticación con JWT

## Endpoints

### Login

POST /login

{
"usuario": "admin",
"password": "1234"
}

### Crear tópico

POST /topicos

### Listar tópicos

GET /topicos

### Buscar tópico

GET /topicos/{id}

### Actualizar tópico

PUT /topicos/{id}

### Eliminar tópico

DELETE /topicos/{id}

## Autor

Proyecto desarrollado para el Challenge ForoHub - Alura Latam