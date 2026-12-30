# Application architecture patterns

One small REST API for vehicles, built three times with Spring Boot 4: with plain layers, as a hexagon and as an onion. The features are the same, so you can
compare only the structure.

| Project | Style | Where the business rules live | What the domain knows |
|---|---|---|---|
| [vehicle-non-hexagonal-architecture](vehicle-non-hexagonal-architecture) | Plain layers | In the service and the entity | JPA and the database |
| [vehicle-hexagonal-architecture](vehicle-hexagonal-architecture) | Hexagonal, or ports and adapters | In the domain, behind ports | Only Java |
| [vehicle-onion-architecture](vehicle-onion-architecture) | Onion | In the domain, called by use cases | Only Java |

## Run it

You need Java 21.

```bash
./mvnw clean verify
./mvnw -pl vehicle-hexagonal-architecture spring-boot:run
```

Then open http://localhost:8080/swagger-ui.html. The data is in memory and is gone after a stop. `src/main/resources/Requests.http` in the hexagonal and the
onion project has requests that you can send from IntelliJ.

## The three styles

### Plain layers

```mermaid
flowchart LR
  controller --> service --> repository --> db[(database)]
```

Each layer calls the next one. One class, `Vehicle`, is both the model and the JPA entity. It's the least code, and a good choice for a small application. The
price: a change of the database can reach the business rules.

### Hexagonal

![The domain in the middle, with ports around it and adapters outside](docs/hexagonal.png)

The picture shows the general idea; this project has one adapter on each side, HTTP and JPA.

- `domain` has the model and the services, without Spring or JPA
- `ports` are the interfaces of the domain: `in` is what it offers, `out` is what it needs
- `adapters` connect the outside: `inbound` calls a port, `outbound` implements one

### Onion

```mermaid
flowchart LR
  presentation --> application --> domain
  infrastructure --> application
  infrastructure --> domain
```

- `domain` has the model and the repository interface
- `application` has one class for each use case, such as `CreateVehicleUseCase`
- `presentation` and `infrastructure` are the outer ring: REST and JPA

All arrows point to the inside.

## Which one should I use?

| Your situation | A good start |
|---|---|
| A small service that mostly stores and reads data | Plain layers |
| Several ways in or out, such as HTTP, messages and files | Hexagonal |
| Many use cases with their own rules | Onion |

Hexagonal and onion have the same main idea: the domain doesn't know the outside. They need more classes and more mapping, so use them when the business rules
are worth it.

## The structure is tested

- `ArchitectureTest` checks the rules of each style with [ArchUnit](https://www.archunit.org). An import of JPA in a domain class fails the build
- `VehicleApiTest` sends the same requests to all three. Only the list and the type of the year differ: the plain project returns a simple list and the year as
  text

## License

The code is free to use under the [Apache License 2.0](LICENSE).
