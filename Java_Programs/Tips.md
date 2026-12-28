# Java Developer Tips & Tricks

## General coding habits

- Always declare with interface type: `List<>`, `Map<>`, `Set<>` — not `ArrayList<>`
- Use `equals()` for String/Object comparison, never `==`
- Prefer `Optional<T>` over returning `null` from methods
- Use `StringBuilder` when concatenating strings in loops
- Use `try-with-resources` for all I/O — it auto-closes streams
- Make fields `private` by default — expose only what's needed
- Prefer constructor injection over `@Autowired` on fields in Spring

## Common mistakes to avoid

```java
// ❌ NullPointerException if s is null
if (s.equals("hello"))

// ✅ Safe
if ("hello".equals(s))
if (Objects.equals(s, "hello"))

// ❌ Integer division truncates
double avg = sum / count;

// ✅ Cast first
double avg = (double) sum / count;

// ❌ Creates many String objects in a loop
String result = "";
for (String s : list) result += s;

// ✅ Use StringBuilder
StringBuilder sb = new StringBuilder();
for (String s : list) sb.append(s);
String result = sb.toString();
```

## Useful VSCodium shortcuts

| Shortcut | Action |
|---|---|
| `F5` | Start debugging |
| `Ctrl+Shift+B` | Run build task |
| `Ctrl+Shift+P` | Command palette |
| `F12` | Go to definition |
| `Shift+F12` | Find all references |
| `F2` | Rename symbol |
| `Ctrl+.` | Quick fix / add import |
| `Alt+Shift+F` | Format document |
| `Ctrl+/` | Toggle comment |
| `Ctrl+D` | Select next occurrence |
| `` Ctrl+` `` | Integrated terminal |
| `Ctrl+Shift+\`` | New terminal tab |

## How to run Java quickly

```bash
# Single file
javac HelloWorld.java && java HelloWorld

# Maven
mvn exec:java -Dexec.mainClass="com.example.App"

# Gradle
./gradlew run

# Spring Boot
mvn spring-boot:run
```

## Java 17+ features worth knowing

```java
// Records — immutable data class
record Point(int x, int y) {}

// Text blocks
String json = """
    { "name": "Alice" }
    """;

// Pattern matching instanceof
if (obj instanceof String s) { System.out.println(s.length()); }

// Sealed classes
sealed interface Shape permits Circle, Rectangle {}

// Switch expressions
String result = switch (day) {
    case MONDAY, TUESDAY -> "Weekday";
    case SATURDAY, SUNDAY -> "Weekend";
    default -> "Unknown";
};
```

## Debugging tips

- Breakpoint on the line that throws, not before it
- `F8` Step Over, `F7` Step Into, `Shift+F8` Step Out
- Read the full stack trace — bottom line is usually the root cause
- `System.out.println()` is fine for learning — remove before committing

## Learning resources

| Resource | Link |
|---|---|
| Official Java Docs | https://docs.oracle.com/en/java/ |
| Java Tutorials (Oracle) | https://docs.oracle.com/javase/tutorial/ |
| Spring Boot Docs | https://docs.spring.io/spring-boot/docs/current/reference/html/ |
| Spring Initializr | https://start.spring.io |
| Maven Central | https://mvnrepository.com |
| Baeldung | https://www.baeldung.com |
