# Playground

This is your scratch space. Use it to:

- Try out a new concept quickly
- Test a code snippet before adding it to a proper file
- Experiment without worrying about breaking anything

## How to use

Just create any `.java` file here with `public class` matching the filename:

```java
// Scratch.java
public class Scratch {
    public static void main(String[] args) {
        // try anything here
        var list = new java.util.ArrayList<String>();
        list.add("hello");
        list.forEach(System.out::println);
    }
}
```

Run it:

```bash
javac Scratch.java
java Scratch
```

## Tips

- Delete or overwrite files freely — this folder is just for experiments
- Once something works and you understand it, move the concept to the right roadmap folder
- Use `var` for quick type inference without thinking about exact types
- Print everything — that's how you learn
