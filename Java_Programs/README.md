# ☕ Java_Programs — Learning Code

All hands-on Java examples, organized by skill level.
Each folder has a `.java` file + a `Notes.md` quick-reference where relevant.

---

## 📁 Full Structure

```
Java_Programs/
│
├── 01_Beginner/
│   ├── 01_HelloWorld/
│   │   └── HelloWorld.java
│   ├── 02_Variables_DataTypes/
│   │   ├── VariablesDemo.java
│   │   └── Notes.md               ← data types, casting, var
│   ├── 03_Operators/
│   │   └── OperatorsDemo.java
│   ├── 04_Control_Flow/
│   │   ├── ControlFlowDemo.java
│   │   └── Notes.md               ← if/else, switch, ternary
│   ├── 05_Loops/
│   │   ├── LoopsDemo.java
│   │   └── Notes.md               ← for, while, do-while, break/continue
│   ├── 06_Arrays/
│   │   ├── ArraysDemo.java
│   │   └── Notes.md               ← Arrays utility, 2D arrays
│   ├── 07_InputOutput/
│   │   └── InputOutputDemo.java
│   └── 08_Methods/
│       └── MethodsDemo.java
│
├── 02_Intermediate/
│   ├── 01_OOP_Basics/
│   │   ├── OOPDemo.java
│   │   └── Notes.md               ← 4 pillars, class anatomy, static
│   ├── 02_Inheritance/
│   │   └── InheritanceDemo.java
│   ├── 03_Interfaces_AbstractClasses/
│   │   └── InterfacesDemo.java
│   ├── 04_Exception_Handling/
│   │   └── ExceptionDemo.java
│   ├── 05_Collections/
│   │   ├── CollectionsDemo.java
│   │   └── Notes.md               ← ArrayList, HashMap, Set, Comparator
│   └── 06_Strings/
│       ├── StringsDemo.java
│       └── Notes.md               ← String methods, StringBuilder, format
│
├── 03_Advanced/
│   ├── 01_Generics/
│   │   └── GenericsDemo.java
│   ├── 02_Lambda_Streams/
│   │   ├── LambdaStreamsDemo.java
│   │   └── Notes.md               ← Stream API, Optional, Collectors
│   ├── 03_File_IO/
│   │   └── FileIODemo.java
│   ├── 04_Multithreading/
│   │   └── MultithreadingDemo.java
│   └── 05_Functional_Interfaces/
│       └── FunctionalDemo.java
│
├── 04_Pro/
│   ├── 01_Design_Patterns/
│   │   └── DesignPatternsDemo.java
│   ├── 02_Concurrency/
│   │   └── ConcurrencyDemo.java
│   ├── 03_JVM_Internals/
│   │   └── JVMInternalsDemo.java
│   ├── 04_JDBC_Database/
│   │   └── JDBCDemo.java
│   └── 05_Unit_Testing/
│       └── CalculatorTest.java
│
├── 05_DSA/
│   ├── 01_Arrays/
│   │   └── ArrayDSA.java
│   ├── 02_LinkedList/
│   │   └── LinkedListDSA.java
│   ├── 03_Stack/
│   │   └── StackDSA.java
│   ├── 04_Queue/
│   │   └── QueueDSA.java
│   ├── 04_Trees/
│   │   └── TreesDSA.java
│   ├── 05_Sorting/
│   │   └── SortingDSA.java
│   ├── 06_DynamicProgramming/
│   │   └── DPDSA.java
│   ├── 07_Searching/
│   │   └── SearchingDSA.java
│   ├── 08_Hashing/
│   │   └── HashingDSA.java
│   ├── 09_Recursion/
│   │   └── RecursionDSA.java
│   ├── 10_Graphs/
│   │   └── GraphsDSA.java
│   └── 11_Greedy/
│       └── GreedyDSA.java
│
├── 06_Projects/
│   ├── 01_Calculator/
│   │   └── Calculator.java
│   └── README.md
│
├── 07_Playground/
│   ├── Scratch.java
│   └── README.md
│
└── Tips.md                        ← shortcuts, common mistakes, Java 17+ features
```

---

## 🚀 How to Run

```bash
# Navigate to any topic folder and run:
javac FileName.java
java FileName

# Example
cd 01_Beginner/01_HelloWorld
javac HelloWorld.java
java HelloWorld
```

Or press `Ctrl+Shift+B` in VSCodium → **Java: Compile & Run**

---

## 🗺️ Learning Roadmap

### Stage 1 — Beginner
| # | Topic | File | Notes |
|---|---|---|---|
| 1 | Hello World | `HelloWorld.java` | |
| 2 | Variables & Data Types | `VariablesDemo.java` | `Notes.md` |
| 3 | Operators | `OperatorsDemo.java` | |
| 4 | Control Flow | `ControlFlowDemo.java` | `Notes.md` |
| 5 | Loops | `LoopsDemo.java` | `Notes.md` |
| 6 | Arrays | `ArraysDemo.java` | `Notes.md` |
| 7 | Input / Output | `InputOutputDemo.java` | |
| 8 | Methods | `MethodsDemo.java` | |

### Stage 2 — Intermediate
| # | Topic | File | Notes |
|---|---|---|---|
| 1 | OOP Basics | `OOPDemo.java` | `Notes.md` |
| 2 | Inheritance | `InheritanceDemo.java` | |
| 3 | Interfaces & Abstract Classes | `InterfacesDemo.java` | |
| 4 | Exception Handling | `ExceptionDemo.java` | |
| 5 | Collections | `CollectionsDemo.java` | `Notes.md` |
| 6 | Strings | `StringsDemo.java` | `Notes.md` |

### Stage 3 — Advanced
| # | Topic | File | Notes |
|---|---|---|---|
| 1 | Generics | `GenericsDemo.java` | |
| 2 | Lambda & Streams | `LambdaStreamsDemo.java` | `Notes.md` |
| 3 | File I/O | `FileIODemo.java` | |
| 4 | Multithreading | `MultithreadingDemo.java` | |
| 5 | Functional Interfaces | `FunctionalDemo.java` | |

### Stage 4 — Pro
| # | Topic | File |
|---|---|---|
| 1 | Design Patterns | `DesignPatternsDemo.java` |
| 2 | Concurrency | `ConcurrencyDemo.java` |
| 3 | JVM Internals + Reflection | `JVMInternalsDemo.java` |
| 4 | JDBC & Database | `JDBCDemo.java` |
| 5 | Unit Testing (JUnit 5) | `CalculatorTest.java` |

### Stage 5 — DSA
| # | Topic | File | Key Algorithms |
|---|---|---|---|
| 1 | Arrays | `ArrayDSA.java` | Two pointers, sliding window, prefix sum, Kadane's |
| 2 | LinkedList | `LinkedListDSA.java` | Reversal, cycle detection, middle node |
| 3 | Stack | `StackDSA.java` | Balanced brackets, next greater element, min stack |
| 4 | Queue | `QueueDSA.java` | Circular queue, priority queue, BFS |
| 5 | Trees | `TreesDSA.java` | BST, traversals, height, LCA, BFS |
| 6 | Sorting | `SortingDSA.java` | Bubble, Selection, Insertion, Merge, Quick |
| 7 | Dynamic Programming | `DPDSA.java` | Fibonacci, coin change, knapsack, LCS |
| 8 | Searching | `SearchingDSA.java` | Linear, binary, rotated array, first/last occurrence |
| 9 | Hashing | `HashingDSA.java` | Two sum, group anagrams, longest consecutive |
| 10 | Recursion | `RecursionDSA.java` | Permutations, subsets, N-Queens, backtracking |
| 11 | Graphs | `GraphsDSA.java` | BFS, DFS, cycle detection, topological sort, Dijkstra |
| 12 | Greedy | `GreedyDSA.java` | Activity selection, fractional knapsack, jump game |

---

## 💡 Tips

See `Tips.md` in this folder for:
- Common mistakes to avoid
- VSCodium keyboard shortcuts
- Java 17+ features (records, text blocks, sealed classes)
- Debugging tips
