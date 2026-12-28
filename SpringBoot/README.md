# Spring Boot Projects

Spring Boot is the most popular Java framework for building REST APIs, web apps, and microservices.

## Prerequisites

- JDK 17+
- Maven or Gradle
- (Optional) Spring Boot CLI

## Create a new Spring Boot project

### Option 1 — Spring Initializr (recommended)
Go to https://start.spring.io and select:
- Project: Maven
- Language: Java
- Spring Boot: 3.x
- Dependencies: Spring Web, Spring Data JPA, H2 Database

Download and unzip, then:
```bash
cd my-spring-app
mvn spring-boot:run
```

### Option 2 — Maven archetype
```bash
mvn archetype:generate \
  -DgroupId=com.example \
  -DartifactId=my-spring-app \
  -DarchetypeArtifactId=maven-archetype-quickstart
```

## Run Spring Boot

```bash
# Maven
mvn spring-boot:run

# Gradle
./gradlew bootRun

# JAR (after build)
java -jar target/my-spring-app-1.0.jar
```

## Watch mode (auto-restart on file change)
Add `spring-boot-devtools` dependency then run normally. Spring Boot will auto-restart.

## Standard Spring Boot project structure

```
my-spring-app/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/example/
    │   │   ├── Application.java        ← Entry point
    │   │   ├── controller/
    │   │   │   └── HelloController.java
    │   │   ├── service/
    │   │   │   └── HelloService.java
    │   │   ├── repository/
    │   │   │   └── UserRepository.java
    │   │   └── model/
    │   │       └── User.java
    │   └── resources/
    │       └── application.properties  ← Config
    └── test/
        └── java/com/example/
            └── ApplicationTests.java
```

## Learning path for Spring Boot

1. Create a Hello World REST API (`@RestController`, `@GetMapping`)
2. Accept request params and path variables
3. POST requests with `@RequestBody`
4. Service layer (`@Service`)
5. H2 in-memory database + Spring Data JPA (`@Entity`, `@Repository`)
6. Validations (`@Valid`, `@NotNull`)
7. Exception handling (`@ControllerAdvice`)
8. MySQL / PostgreSQL connection
9. JWT Authentication
10. Deploy as JAR / Docker container
