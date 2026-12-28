# Java Streams — Quick Reference Notes
(Equivalent to C# LINQ)

## Stream pipeline structure
```
source → intermediate ops (lazy) → terminal op (triggers execution)
```

## Creating streams
```java
list.stream()                        // from collection
Arrays.stream(arr)                   // from array
Stream.of("a", "b", "c")            // from values
IntStream.range(1, 10)               // 1..9
IntStream.rangeClosed(1, 10)         // 1..10
Stream.generate(Math::random)        // infinite
Stream.iterate(0, n -> n + 2)        // 0,2,4,6,...
```

## Intermediate operations (lazy)
```java
.filter(n -> n > 5)                  // keep matching
.map(n -> n * 2)                     // transform
.mapToInt(String::length)            // → IntStream
.flatMap(list -> list.stream())      // flatten nested
.sorted()                            // natural order
.sorted(Comparator.reverseOrder())   // custom order
.distinct()                          // remove duplicates
.limit(5)                            // take first 5
.skip(3)                             // skip first 3
.peek(System.out::println)           // debug side-effect
```

## Terminal operations (trigger execution)
```java
.collect(Collectors.toList())
.collect(Collectors.toSet())
.collect(Collectors.toMap(k, v))
.collect(Collectors.joining(", "))
.collect(Collectors.counting())
.collect(Collectors.groupingBy(…))
.forEach(System.out::println)
.count()
.findFirst()                         // → Optional<T>
.min() / .max()                      // → Optional<T>
.anyMatch() / .allMatch() / .noneMatch()
.reduce(0, Integer::sum)
.toArray()
.toList()                            // Java 16+ shorthand
```

## Common patterns
```java
// filter + collect
list.stream().filter(s -> s.startsWith("A")).toList();

// map + collect
list.stream().map(String::length).collect(Collectors.toList());

// top N by field
students.stream()
    .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
    .limit(3)
    .forEach(System.out::println);

// groupingBy
Map<String, List<Student>> bySubject =
    students.stream().collect(Collectors.groupingBy(Student::getSubject));

// sum / average
int total = numbers.stream().mapToInt(Integer::intValue).sum();
OptionalDouble avg = students.stream().mapToDouble(Student::getGpa).average();
```

## Optional
```java
Optional<String> opt = Optional.ofNullable(value);
opt.isPresent()
opt.orElse("default")
opt.orElseGet(() -> compute())
opt.ifPresent(System.out::println)
opt.map(String::toUpperCase)
```

## Key things to remember
- Streams are **lazy** — nothing runs until a terminal op is called
- Streams are **one-use** — cannot be reused after terminal op
- Use `parallelStream()` only for large datasets (thread safety matters)
- `collect(Collectors.toList())` == `.toList()` in Java 16+
