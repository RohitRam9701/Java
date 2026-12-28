# Loops — Quick Reference Notes

## Loop types
```java
for (int i = 0; i < 10; i++) { }       // classic for
for (String s : list) { }              // enhanced for (for-each)
while (condition) { }                  // while — check before
do { } while (condition);             // do-while — runs at least once
```

## break vs continue
```java
break;      // exit the loop entirely
continue;   // skip current iteration, go to next
```

## Nested loops
```java
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 3; j++) {
        System.out.print(i * j + " ");
    }
    System.out.println();
}
```

## Key things to remember
- Use `for` when you know the number of iterations
- Use `while` when you loop until a condition changes
- Use `do-while` when the body must run at least once
- Prefer enhanced `for` over index-based when you don't need the index
- `break` inside nested loops only exits the innermost loop
