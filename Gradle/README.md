# Gradle Projects

Gradle is a flexible build tool used by Android and many enterprise Java projects.

## Create a new Gradle project

```bash
mkdir my-gradle-app
cd my-gradle-app
gradle init --type java-application
gradle run
```

## Common Gradle commands

| Command | What it does |
|---|---|
| `./gradlew build` | Compile + test + package |
| `./gradlew run` | Run the application |
| `./gradlew test` | Run tests |
| `./gradlew clean` | Delete build/ folder |
| `./gradlew dependencies` | Show dependency tree |
| `./gradlew tasks` | List all available tasks |
| `./gradlew jar` | Build a JAR file |

> On Windows use `gradlew.bat` instead of `./gradlew`

## Standard Gradle project structure

```
my-gradle-app/
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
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
