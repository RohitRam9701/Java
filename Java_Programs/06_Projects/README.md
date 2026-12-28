# Projects

Build these projects in order. Each one applies concepts from the roadmap.

## Beginner Projects

| Project | Concepts Used | Folder |
|---|---|---|
| Calculator | Variables, operators, switch | `01_Calculator/` |
| Number Guessing Game | Random, loops, scanner | `02_GuessingGame/` |
| Student Grade Manager | Arrays, methods, sorting | `03_GradeManager/` |
| ATM Simulator | OOP, encapsulation, switch | `04_ATM/` |

## Intermediate Projects

| Project | Concepts Used | Folder |
|---|---|---|
| Bank Account System | OOP, inheritance, exceptions | `05_BankSystem/` |
| Library Management | Collections, HashMap, ArrayList | `06_Library/` |
| Contact Book | File I/O, serialization | `07_ContactBook/` |
| Quiz App | Generics, collections, file I/O | `08_QuizApp/` |

## Advanced Projects

| Project | Concepts Used | Folder |
|---|---|---|
| Multi-threaded Download Manager | Threads, ExecutorService | `09_DownloadManager/` |
| JSON Parser (simple) | Strings, recursion, maps | `10_JSONParser/` |
| Mini Database (in-memory) | HashMap, generics, lambda | `11_MiniDB/` |
| Chat App (console) | Sockets, threads | `12_ChatApp/` |

## Pro Projects (Spring Boot)

| Project | Concepts Used | Folder |
|---|---|---|
| REST API — Todo App | Spring Boot, JPA, H2 | `13_TodoAPI/` |
| REST API — Student Management | CRUD, validation, MySQL | `14_StudentAPI/` |
| REST API — E-commerce (basic) | Relations, DTOs, pagination | `15_EcommerceAPI/` |
| JWT Auth Service | Spring Security, JWT | `16_AuthService/` |

---

## How to start a project

```bash
# Console project (no build tool)
mkdir 01_Calculator
cd 01_Calculator
# create Calculator.java and run:
javac Calculator.java
java Calculator

# Maven project
mvn archetype:generate -DgroupId=com.example -DartifactId=Calculator -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false

# Spring Boot project
# Go to https://start.spring.io and download a starter
```
