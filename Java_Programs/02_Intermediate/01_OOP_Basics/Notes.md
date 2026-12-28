# OOP — Quick Reference Notes

## 4 Pillars

| Pillar | What it means | Keyword |
|---|---|---|
| Encapsulation | Hide data, expose via methods | `private` + getters/setters |
| Inheritance | Child class reuses parent class | `extends` |
| Polymorphism | Same method, different behaviour | `@Override` |
| Abstraction | Hide implementation details | `abstract`, `interface` |

## Class anatomy
```java
class Animal {
    private String name;          // encapsulated field
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    public String getName() { return name; }
    public void   setName(String name) { this.name = name; }

    public void speak() { System.out.println(name + " makes a sound"); }

    public static String kingdom() { return "Animalia"; } // static — belongs to class

    @Override
    public String toString() { return "Animal{name=" + name + "}"; }
}
```

## Inheritance
```java
class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);     // MUST be first line
        this.breed = breed;
    }

    @Override
    public void speak() { System.out.println(getName() + " barks!"); }
}
```

## Abstract class vs Interface

| | Abstract Class | Interface |
|---|---|---|
| Instantiate | ❌ No | ❌ No |
| Constructor | ✅ Yes | ❌ No |
| Abstract methods | ✅ Yes | ✅ Yes (all by default) |
| Concrete methods | ✅ Yes | ✅ `default` methods only |
| Fields | ✅ Any | `public static final` only |
| Multiple inherit | ❌ No | ✅ Yes |
| Use when | "is-a" with shared state | "can-do" contract |

## Polymorphism
```java
Animal a = new Dog("Rex", 3, "Lab"); // parent ref → child object
a.speak();                           // calls Dog's speak() at runtime

Animal[] animals = { new Dog(...), new Cat(...) };
for (Animal x : animals) x.speak(); // each uses its own version
```

## instanceof (Java 16+ pattern variable)
```java
if (a instanceof Dog d) {
    d.fetch(); // already cast — no explicit cast needed
}
```

## Key rules
- A class can `extend` only ONE class
- A class can `implement` MULTIPLE interfaces
- `super.method()` calls parent's version
- `final class` cannot be extended; `final method` cannot be overridden
- Constructor is NOT inherited
