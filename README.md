# Demo — Skeleton

## Stack
- Java 25 (LTS)
- Spring Boot 4.x
- Gradle (Kotlin DSL)

## Cómo correr

```bash
./gradlew bootRun
```

## Cómo testear

```bash
./gradlew test
```

## Estructura

```
src/main/java/com/org/demo/
├── domain/
│   ├── model/       # Entidades, value objects, errores de dominio
│   └── port/        # Interfaces (puertos)
├── application/     # Casos de uso
├── infrastructure/  # Adaptadores
└── interfaces/
    └── rest/        # Controllers REST, DTOs, exception handlers
```

## Regla de dependencia
Las capas internas no conocen a las externas. El dominio no importa nada de Spring, JPA ni HTTP.
