# tarefas-api

Simple task management REST API built with Spring Boot while learning Java backend development.

## Stack

- Java + Spring Boot
- Spring Data JPA
- H2 in-memory database

## Running

```bash
mvn spring-boot:run
```

Server starts at `http://localhost:8080`

## Endpoints

| Method | Route | Description |
|--------|-------|-------------|
| GET | `/tarefas` | list all tasks |
| GET | `/tarefas/{id}` | get task by id |
| POST | `/tarefas` | create task |
| DELETE | `/tarefas/{id}` | delete task |

## Example

```bash
POST /tarefas
{
  "titulo": "study spring boot",
  "concluida": false
}
```

## H2 Console

`http://localhost:8080/h2-console` — JDBC URL: `jdbc:h2:mem:tarefasdb`
