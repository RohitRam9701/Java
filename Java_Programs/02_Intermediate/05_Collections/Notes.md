# Collections — Quick Reference Notes

## Choose the right collection

| Need | Use |
|---|---|
| Ordered list, duplicates ok | `ArrayList` |
| Fast insert/delete at ends | `LinkedList` |
| No duplicates, fast lookup | `HashSet` |
| No duplicates, sorted | `TreeSet` |
| Key-value pairs, fast lookup | `HashMap` |
| Key-value pairs, sorted keys | `TreeMap` |
| Insertion-order map | `LinkedHashMap` |
| Thread-safe list | `CopyOnWriteArrayList` |
| Thread-safe map | `ConcurrentHashMap` |
| FIFO queue | `LinkedList` as `Queue` |
| Priority queue (min/max heap) | `PriorityQueue` |

## ArrayList quick reference
```java
List<String> list = new ArrayList<>();
list.add("Alice");          list.add(0, "Zara");  // insert at index
list.get(0);                list.remove("Alice");  // remove by value
list.remove(0);             list.size();
list.contains("Alice");     list.indexOf("Alice");
Collections.sort(list);     Collections.reverse(list);
```

## HashMap quick reference
```java
Map<String, Integer> map = new HashMap<>();
map.put("Alice", 95);
map.get("Alice");                    // 95
map.getOrDefault("Bob", 0);         // 0 if not found
map.containsKey("Alice");
map.remove("Alice");
map.put("Alice", 99);               // overwrites

// Iterate
for (Map.Entry<String, Integer> e : map.entrySet()) { ... }
map.forEach((k, v) -> System.out.println(k + " → " + v));
```

## HashSet quick reference
```java
Set<String> set = new HashSet<>();
set.add("Java");            // duplicate add is silently ignored
set.contains("Java");
set.remove("Java");
set.size();
```

## Sorting with Comparator
```java
list.sort(Comparator.comparingInt(String::length));
students.sort(Comparator.comparingDouble(Student::getGpa).reversed());
```

## Arrays ↔ List
```java
List<String> list = new ArrayList<>(Arrays.asList("a", "b", "c"));
String[] arr = list.toArray(new String[0]);
```

## Key things to remember
- Always declare with interface type: `List<>`, `Map<>`, `Set<>` not `ArrayList<>`
- `HashMap` is unordered — use `LinkedHashMap` to preserve insertion order
- `TreeMap`/`TreeSet` sort automatically — elements must implement `Comparable`
- `ArrayList` random access O(1); `LinkedList` insert/delete at ends O(1)
