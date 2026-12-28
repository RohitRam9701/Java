# Control Flow — Quick Reference Notes

## if / else if / else
```java
if (x > 0) { ... }
else if (x < 0) { ... }
else { ... }
```

## Switch (enhanced, Java 14+)
```java
String result = switch (day) {
    case "Mon", "Tue" -> "Weekday";
    case "Sat", "Sun" -> "Weekend";
    default           -> "Unknown";
};
```

## Ternary
```java
String msg = (age >= 18) ? "Adult" : "Minor";
```

## Key things to remember
- `switch` on String is case-sensitive
- Classic `switch` needs `break` to prevent fall-through
- Enhanced `switch` with `->` does NOT fall through — no `break` needed
- `default` branch is optional but recommended
