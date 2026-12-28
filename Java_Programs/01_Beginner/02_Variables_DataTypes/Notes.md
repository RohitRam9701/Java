# Java Basics — Quick Reference Notes

## Data Types

| Type | Size | Range | Example |
|---|---|---|---|
| `byte` | 1B | -128 to 127 | `byte b = 10;` |
| `short` | 2B | -32768 to 32767 | `short s = 1000;` |
| `int` | 4B | ~±2 billion | `int n = 42;` |
| `long` | 8B | ~±9.2 × 10¹⁸ | `long l = 100L;` |
| `float` | 4B | 6-7 decimal digits | `float f = 3.14f;` |
| `double` | 8B | 15-16 decimal digits | `double d = 3.14;` |
| `char` | 2B | Unicode character | `char c = 'A';` |
| `boolean` | 1b | true / false | `boolean b = true;` |

## Variable declaration
```java
int age = 25;                      // primitive
String name = "Alice";             // reference
final double PI = 3.14;            // constant
var score = 95;                    // type inferred (Java 10+)
```

## Type casting
```java
int x = 10;
double y = x;          // widening  (automatic)
int z = (int) 9.99;    // narrowing (explicit) → 9
```

## Key things to remember
- `==` compares references for objects — always use `.equals()` for Strings
- Integer division truncates: `7 / 2 = 3`, not 3.5 — use `7.0 / 2` for decimal
- `String` is immutable — use `StringBuilder` for heavy concatenation
- `char` uses single quotes `'A'`, `String` uses double quotes `"Alice"`
- Arrays are zero-indexed: first element is `arr[0]`
