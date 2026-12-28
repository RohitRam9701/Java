# Spring Boot — Quick Reference Notes

## Core Annotations

### Entry point
```java
@SpringBootApplication  // = @Configuration + @EnableAutoConfiguration + @ComponentScan
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

### Stereotype annotations
```java
@Component      // generic Spring-managed bean
@Service        // service layer
@Repository     // data access layer (wraps DB exceptions too)
@RestController // = @Controller + @ResponseBody — returns JSON
@Autowired      // inject dependency (prefer constructor injection)
@Value("${app.name}")  // inject from application.properties
```

### REST Controller
```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    @GetMapping              // GET /api/users
    @GetMapping("/{id}")     // GET /api/users/5  → @PathVariable Long id
    @PostMapping             // POST               → @RequestBody @Valid User user
    @PutMapping("/{id}")     // PUT
    @DeleteMapping("/{id}")  // DELETE
    @GetMapping("/search")   // GET ?name=Alice   → @RequestParam String name
}
```

### Entity + Repository
```java
@Entity @Table(name="users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String name;
    @Email private String email;
}

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByName(String name);
    @Query("SELECT u FROM User u WHERE u.name LIKE %:name%")
    List<User> searchByName(@Param("name") String name);
}
```

## application.properties
```properties
server.port=8080

# H2 (dev/testing)
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true

# MySQL (production)
# spring.datasource.url=jdbc:mysql://localhost:3306/mydb
# spring.datasource.username=root
# spring.datasource.password=secret

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Validation annotations
```java
@NotNull  @NotBlank  @NotEmpty
@Size(min=2, max=50)
@Min(0)   @Max(100)
@Email    @Pattern(regexp="…")
@Positive
```

## Exception handling
```java
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(ResourceNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }
}
```

## HTTP Status codes
| Code | Meaning | Use when |
|---|---|---|
| 200 | OK | GET, PUT success |
| 201 | Created | POST success |
| 204 | No Content | DELETE success |
| 400 | Bad Request | Validation failure |
| 401 | Unauthorized | Not logged in |
| 403 | Forbidden | No permission |
| 404 | Not Found | Resource missing |
| 500 | Internal Server Error | Unhandled exception |

## Run commands
```bash
mvn spring-boot:run
./gradlew bootRun
java -jar target/app.jar
```
