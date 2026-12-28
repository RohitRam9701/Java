# Maven Projects

Maven is a build automation and dependency management tool for Java.

## Create a new Maven project

```bash
mvn archetype:generate -DgroupId=com.example -DartifactId=my-app -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
cd my-app
mvn package
java -cp target/my-app-1.0-SNAPSHOT.jar com.example.App
```

## Common Maven commands

| Command | What it does |
|---|---|
| `mvn compile` | Compile source code |
| `mvn test` | Run tests |
| `mvn package` | Build JAR |
| `mvn clean` | Delete target/ folder |
| `mvn clean install` | Clean + compile + test + package |
| `mvn exec:java -Dexec.mainClass="com.example.App"` | Run main class |
| `mvn dependency:tree` | Show dependency tree |

## Standard Maven project structure

```
my-app/
├── pom.xml
└── src/
    ├── main/
    │   └── java/
    │       └── com/example/
    │           └── App.java
    └── test/
        └── java/
            └── com/example/
                └── AppTest.java
```

## Minimal pom.xml template

```xml
<project>
  <modelVersion>4.0.0</modelVersion>
  <groupId>com.example</groupId>
  <artifactId>my-app</artifactId>
  <version>1.0</version>

  <properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
  </properties>

  <dependencies>
    <!-- Add dependencies here -->
  </dependencies>
</project>
```
