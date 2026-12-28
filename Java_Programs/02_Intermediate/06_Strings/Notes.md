# Strings — Quick Reference Notes

## Common String methods
```java
s.length()              s.charAt(i)             s.substring(a, b)
s.indexOf("x")          s.contains("x")         s.startsWith("x")
s.toUpperCase()         s.toLowerCase()         s.trim() / s.strip()
s.replace("a","b")      s.split(",")            String.join(",", arr)
s.equals("x")           s.equalsIgnoreCase("x")
String.format("Name: %s, Age: %d", name, age)
s.isEmpty()             s.isBlank()             s.repeat(n)
```

## String comparison — always use equals()
```java
String a = "hello";
String b = new String("hello");
a == b        // false — different objects
a.equals(b)   // true  — same content ✅
"hello".equals(a)  // safe even if a is null
```

## StringBuilder (mutable — use in loops)
```java
StringBuilder sb = new StringBuilder();
sb.append("Hello").append(" ").append("World");
sb.insert(5, ",");
sb.delete(0, 3);
sb.reverse();
sb.toString();   // convert back to String
```

## String formatting
```java
String.format("%-10s %5d %.2f", name, age, gpa)
"Hello %s".formatted(name)   // Java 15+
System.out.printf("Pi = %.4f%n", Math.PI)
```

## Key things to remember
- `String` is immutable — every operation creates a new object
- Use `StringBuilder` when building strings in a loop
- Never use `==` to compare Strings
- `trim()` removes ASCII whitespace; `strip()` is Unicode-aware (prefer `strip()`)
