# ☕ Java — Beginner to Pro Developer

A complete, structured Java workspace for VSCodium / Open VSX.
Covers everything from your first `Hello World` to production-ready Spring Boot APIs.

---

## 📁 Workspace Structure

```
Java/
├── .vscode/
│   ├── settings.json        ← Editor, terminal (integrated + external), Java config
│   ├── extensions.json      ← Open VSX extension recommendations
│   ├── launch.json          ← F5 debug configs (single file, Spring Boot, remote JVM)
│   └── tasks.json           ← Ctrl+Shift+B tasks (javac, Maven, Gradle, Spring Boot)
│
├── Java_Programs/           ← All learning code, topic by topic
│   ├── 01_Beginner/
│   ├── 02_Intermediate/
│   ├── 03_Advanced/
│   ├── 04_Pro/
│   ├── 05_DSA/
│   ├── 06_Projects/
│   └── 07_Playground/
│
├── Maven/                   ← Maven project templates and reference
├── Gradle/                  ← Gradle project templates and reference
├── SpringBoot/              ← Spring Boot templates (pom, application.properties)
│
├── Notes/
│   ├── Basics.md
│   ├── OOP.md
│   ├── Collections.md
│   ├── LINQ_Streams.md      ← Java Streams (same idea as C# LINQ)
│   ├── Spring.md
│   └── Tips.md
│
└── README.md                ← This file
```

---

## 🚀 How to Run Java

### Prerequisites
Install **JDK 17+** from https://adoptium.net

```bash
# Verify installation
java -version
javac -version
```

### Single file (no build tool)
```bash
cd Java_Programs/01_Beginner/01_HelloWorld
javac HelloWorld.java
java HelloWorld
```

### One-step compile & run (VS Code task)
Press `Ctrl+Shift+B` → select **Java: Compile & Run**

### Maven project
```bash
cd Maven/my-app
mvn compile
mvn exec:java -Dexec.mainClass="com.example.App"
# or just:
mvn clean install && java -jar target/my-app-1.0.jar
```

### Gradle project
```bash
cd Gradle/my-app
./gradlew run        # Windows: gradlew.bat run
```

### Spring Boot
```bash
cd SpringBoot/my-spring-app
mvn spring-boot:run
# or
./gradlew bootRun
```

---

## 🗺️ Full Learning Roadmap

### Stage 1 — Beginner `Java_Programs/01_Beginner/`
*Time: 2–4 weeks*

| # | Topic | File | What You Learn |
|---|---|---|---|
| 1 | Hello World | `HelloWorld.java` | Syntax, main method, println |
| 2 | Variables & Data Types | `VariablesDemo.java` | int, double, char, boolean, String, var, casting |
| 3 | Operators | `OperatorsDemo.java` | Arithmetic, relational, logical, bitwise, ternary |
| 4 | Control Flow | `ControlFlowDemo.java` | if/else, switch, enhanced switch |
| 5 | Loops | `LoopsDemo.java` | for, while, do-while, enhanced for, break, continue |
| 6 | Arrays | `ArraysDemo.java` | 1D/2D arrays, Arrays utility, sort, search |

---

### Stage 2 — Intermediate `Java_Programs/02_Intermediate/`
*Time: 4–6 weeks*

| # | Topic | File | What You Learn |
|---|---|---|---|
| 1 | OOP Basics | `OOPDemo.java` | Classes, objects, constructors, encapsulation, this, static |
| 2 | Inheritance | `InheritanceDemo.java` | extends, super, @Override, polymorphism, instanceof |
| 3 | Interfaces & Abstract | `InterfacesDemo.java` | interface, abstract class, default methods, multiple interfaces |
| 4 | Exception Handling | `ExceptionDemo.java` | try/catch/finally, custom exceptions, throws, multi-catch |
| 5 | Collections | `CollectionsDemo.java` | ArrayList, LinkedList, HashSet, TreeSet, HashMap, TreeMap |
| 6 | Strings | `StringsDemo.java` | String methods, StringBuilder, formatting, comparison |

---

### Stage 3 — Advanced `Java_Programs/03_Advanced/`
*Time: 4–6 weeks*

| # | Topic | File | What You Learn |
|---|---|---|---|
| 1 | Generics | `GenericsDemo.java` | Generic classes, methods, bounded types, wildcards |
| 2 | Lambda & Streams | `LambdaStreamsDemo.java` | Lambda, Stream API, filter/map/reduce, Collectors, Optional |
| 3 | File I/O | `FileIODemo.java` | BufferedReader/Writer, NIO.2, Files, Path, try-with-resources |
| 4 | Multithreading | `MultithreadingDemo.java` | Thread, Runnable, synchronized, sleep, join, lifecycle |
| 5 | Functional Interfaces | `FunctionalDemo.java` | Predicate, Function, Consumer, Supplier, BiFunction, pipelines |

---

### Stage 4 — Pro `Java_Programs/04_Pro/`
*Time: 6–8 weeks*

| # | Topic | File | What You Learn |
|---|---|---|---|
| 1 | Design Patterns | `DesignPatternsDemo.java` | Singleton, Factory, Builder, Decorator, Observer, Strategy |
| 2 | Concurrency | `ConcurrencyDemo.java` | ExecutorService, CompletableFuture, AtomicInteger, CountDownLatch |
| 3 | JVM Internals | `JVMInternalsDemo.java` | Heap/Stack, GC, classloading, string pool, Reflection API |
| 4 | JDBC & Database | `JDBCDemo.java` | CRUD, PreparedStatement, transactions, batch insert (H2) |
| 5 | Unit Testing | `CalculatorTest.java` | JUnit 5, @Test, @ParameterizedTest, assertThrows, assertAll |

---

### Stage 5 — DSA `Java_Programs/05_DSA/`
*Time: 6–10 weeks*

| # | Topic | File | Key Algorithms |
|---|---|---|---|
| 1 | Arrays | `ArrayDSA.java` | Two pointers, sliding window, prefix sum, Kadane's |
| 2 | LinkedList | `LinkedListDSA.java` | Reversal, cycle detection, merge, middle node |
| 3 | Stack | `StackDSA.java` | Balanced brackets, next greater element, min stack |
| 4 | Trees | `TreesDSA.java` | BST insert/search, traversals, height, LCA, BFS |
| 5 | Sorting | `SortingDSA.java` | Bubble, Selection, Insertion, Merge Sort, Quick Sort, Binary Search |
| 6 | Dynamic Programming | `DPDSA.java` | Fibonacci, coin change, knapsack, LCS, climbing stairs |

---

### Stage 6 — Projects `Java_Programs/06_Projects/`

| Level | Project | Concepts |
|---|---|---|
| Beginner | Calculator | Scanner, switch, methods, exceptions |
| Beginner | Number Guessing Game | Random, loops, conditionals |
| Beginner | Student Grade Manager | Arrays, sorting, methods |
| Intermediate | Bank Account System | OOP, inheritance, exceptions |
| Intermediate | Library Management | Collections, HashMap |
| Intermediate | Contact Book | File I/O, serialization |
| Advanced | Multi-threaded Download Sim | Threads, ExecutorService |
| Advanced | Mini In-Memory Database | Generics, HashMap, lambda |
| Pro | REST API — Todo App | Spring Boot, JPA, H2 |
| Pro | REST API — Student CRUD | Spring Boot, MySQL, validation |
| Pro | JWT Auth Service | Spring Security, JWT tokens |

---

### Stage 7 — Professional Java Developer

After completing the roadmap above:

| Topic | Tool / Framework | Notes |
|---|---|---|
| Build tools | Maven, Gradle | Already covered in `Maven/` and `Gradle/` |
| REST APIs | Spring Boot | Already covered in `SpringBoot/` |
| ORM | Hibernate / Spring Data JPA | Comes with Spring Boot |
| Database | MySQL, PostgreSQL | Replace H2 in `application.properties` |
| API Testing | Postman, curl | Test your Spring Boot endpoints |
| Caching | Redis + Spring Cache | `@Cacheable`, `@CacheEvict` |
| Security | Spring Security + JWT | Authentication & authorization |
| Testing | JUnit 5 + Mockito | Unit + integration tests |
| Containerize | Docker | `Dockerfile` + `docker-compose.yml` |
| CI/CD | GitHub Actions | Auto-build and deploy on push |
| Deploy | Railway, Render, AWS EC2 | Host your Spring Boot app |

---

## 🔌 Extensions (VSCodium / Open VSX only)

Install via `Ctrl+Shift+X` → search by ID:

| Extension | ID | Purpose |
|---|---|---|
| Java Language Support | `redhat.java` | IntelliSense, refactoring, Go to Definition |
| Java Debugger | `vscjava.vscode-java-debug` | F5 debugging |
| Java Test Runner | `vscjava.vscode-java-test` | JUnit 5 in the sidebar |
| Maven for Java | `vscjava.vscode-maven` | Maven project support |
| Gradle for Java | `vscjava.vscode-gradle` | Gradle project support |
| Error Lens | `usernamehw.errorlens` | Inline error highlighting |
| GitLens | `eamodio.gitlens` | Git history and blame |
| EditorConfig | `editorconfig.editorconfig` | Consistent code style |
| Better Comments | `aaron-bond.better-comments` | Color-coded TODO/NOTE/! comments |
| Material Icon Theme | `pkief.material-icon-theme` | Better file icons |

> **Do NOT install** `formulahendry.code-runner` — redundant for Java.
> Use `javac`/`java`, Maven, Gradle, or the VS Code tasks instead.

---

## ⌨️ Key Shortcuts

| Shortcut | Action |
|---|---|
| `F5` | Run / Debug current config |
| `Ctrl+Shift+B` | Run build task (Compile & Run) |
| `Ctrl+Shift+P` | Command palette |
| `F12` | Go to definition |
| `Shift+F12` | Find all references |
| `F2` | Rename symbol |
| `Ctrl+.` | Quick fix / add import |
| `Alt+Shift+F` | Format document |
| `` Ctrl+` `` | Open integrated terminal |
| `Ctrl+Shift+\`` | Open new terminal tab |

---

## 💡 Tips

1. **Type every example** — don't copy-paste. Muscle memory matters.
2. **Break things on purpose** — remove keywords, change types, read the errors.
3. Use `var` when the type is obvious, full type declaration when clarity helps.
4. Always use `.equals()` to compare Strings, never `==`.
5. Use `StringBuilder` in loops, not `String +=`.
6. Read the full stack trace — the bottom line is usually where the bug started.
7. Official Java Docs: https://docs.oracle.com/en/java/javase/17/docs/api/
8. Baeldung for practical tutorials: https://www.baeldung.com
9. Spring Boot reference: https://docs.spring.io/spring-boot/docs/current/reference/html/

---

## 🔗 Resources

| Resource | Link |
|---|---|
| JDK Download (Adoptium) | https://adoptium.net |
| Official Java Tutorial | https://docs.oracle.com/javase/tutorial/ |
| Java API Docs | https://docs.oracle.com/en/java/javase/17/docs/api/ |
| Spring Initializr | https://start.spring.io |
| Maven Central | https://mvnrepository.com |
| Baeldung | https://www.baeldung.com |
| Open VSX Registry | https://open-vsx.org |

---

*Built for VSCodium + Open VSX + JDK 17+ on Windows.*
