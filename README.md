# Events portal (equipa05_comp2)

University team project for **Programming Lab** (Laboratório de Programação) at Universidade Portucalense, built by a team of 4 in late 2025.

A REST API to manage academic events at a university: people sign in, promoters ask for events (talks, workshops and other events), participants sign up, and everyone can rate what they attended.

**Stack:** Java 21, Spring Boot 3.5, Spring Data JPA (Hibernate), MySQL, Lombok, Maven.

## How it is organised

The code follows a layered structure, one package per layer:

```text
model/        JPA entities (Person, Promotor, Participante, Evento, Palestra, Pedido, Inscricao, Avaliacao...)
DTO/          what the API sends and receives, so entities are never exposed directly
Mapper/       converts between entities and DTOs (also avoids JSON recursion between related entities)
repository/   Spring Data JPA repositories
service/      business rules
controller/   REST endpoints
```

## Main endpoints

| Resource | Base path | Operations |
|---|---|---|
| People and login | `/persons` | list, create, delete, change role or password, `POST /persons/login` |
| Event requests | `/pedido` | list, get, create, update, delete |
| Ratings | `/avaliacao` | list, get, create, delete |
| Sign-ups | `/api/inscricoes` | list, get, create, delete |
| Other events | `/api/outros-eventos` | list, get, create, update, delete |
| Talks | `/palestras` | create |

## Run it locally

You need Java 21 and a MySQL server running on `localhost:3306`. The database `equipa05_comp2` is created on the first run.

1. Set your own MySQL user and password in `src/main/resources/application.properties`.
2. Start the API:

```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080`.

## Team

Four students, each owning part of the domain and working on separate branches merged through pull requests.

- **Pedro Nobre** ([@NobreEng](https://github.com/NobreEng)): event requests and ratings (`Pedido`, `Avaliacao`), from entities to DTOs, mappers, services and controllers.
- [@ZeP3dro](https://github.com/ZeP3dro): people, promoters and participants.
- [@A1res16](https://github.com/A1res16): sign-ups and event types.
- [@RodriMMig](https://github.com/RodriMMig): events with inheritance (talks and other events).
