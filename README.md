# Java Generics — Classroom Demo

A single-file, progressive tutorial that introduces Java Generics from first principles. Designed for instructors to walk through live and for students to experiment with on their own.

---

## What's in the Project

The entire demo lives in **`GenericBox.java`**. It contains six supporting classes/interfaces and a `main` method that exercises each one with clear, labeled output.

### Classes and Interfaces

| # | Name | Concept | Key Idea |
|---|------|---------|----------|
| 1 | `UnsafeBox` | No generics | Stores `Object`, requires manual casting, risks `ClassCastException` at runtime. |
| 2 | `Box<T>` | Generic class | Single type parameter `T` eliminates casts and catches type mismatches at compile time. |
| 3 | `MathBox<T extends Number>` | Bounded type parameter | Restricts `T` to `Number` and its subclasses, so methods like `doubleValue()` are guaranteed available. |
| 4 | `Pair<K, V>` | Multiple type parameters | Shows that a class can carry more than one type parameter, useful for key-value style data. |
| 5 | `Transformer<T, R>` | Generic interface | Defines a contract where input type `T` and return type `R` are both parameterized. |
| 6 | `UpperCaseTransformer` | Concrete implementation | Implements `Transformer<String, String>` — both input and output are `String`. |
| 7 | `StringLengthTransformer` | Concrete implementation | Implements `Transformer<String, Integer>` — input is `String`, output is `Integer`. |

### Generic Methods (in `GenericBox`)

| Method | Signature | Concept |
|--------|-----------|---------|
| `printArray` | `<T> void printArray(T[] items)` | A **generic method** — the type parameter `<T>` is declared on the method itself, not the class. Works with any reference-type array. |
| `printBox` | `void printBox(Box<?> box)` | **Unbounded wildcard** — accepts a `Box` of any type without knowing or caring what that type is. |
| `sumOfList` | `double sumOfList(List<? extends Number> list)` | **Upper-bounded wildcard** — accepts a `List` of `Integer`, `Double`, or any other `Number` subclass. |

---

## Generics Principles Covered

### 1. Type Safety Without Casting

Before generics, collections stored `Object` and every retrieval required a cast:

```java
Object item = box.get();
String s = (String) item;  // compiles, but crashes if item isn't a String
```

Generics move this check to compile time. `Box<String>` guarantees that `get()` returns a `String` — no cast, no runtime surprise.

### 2. Type Parameters (`<T>`, `<K, V>`)

A type parameter is a placeholder filled in when the class is used:

- `Box<T>` — one parameter, used for the stored item.
- `Pair<K, V>` — two parameters, one for the key and one for the value.

By convention, single uppercase letters are used: `T` (type), `K` (key), `V` (value), `E` (element), `R` (return type).

### 3. Bounded Type Parameters (`<T extends X>`)

`MathBox<T extends Number>` restricts `T` so that only `Number` subclasses (`Integer`, `Double`, `Long`, etc.) are accepted. Inside the class, you can safely call any `Number` method on `T`. Attempting to create a `MathBox<String>` is a compile error.

### 4. Generic Methods

A method can declare its own type parameter independently of its class:

```java
public static <T> void printArray(T[] items) { ... }
```

The compiler infers `T` from the argument, so callers write `printArray(numbers)` rather than `GenericBox.<Integer>printArray(numbers)`.

### 5. Wildcards

Wildcards let you write flexible APIs that accept a family of generic types:

| Wildcard | Meaning | When to Use |
|----------|---------|-------------|
| `<?>` | Unknown type | Read-only access where the type doesn't matter. |
| `<? extends T>` | `T` or any subtype | Reading values out (producer). |
| `<? super T>` | `T` or any supertype | Writing values in (consumer). |

The demo shows `<?>` in `printBox` and `<? extends Number>` in `sumOfList`. The **PECS** mnemonic (Producer Extends, Consumer Super) is the standard guideline for choosing between them.

### 6. Generic Interfaces

`Transformer<T, R>` defines a single method `R transform(T input)`. Implementing classes fix the type parameters to concrete types, giving compile-time guarantees on both input and output. This is the same pattern behind `java.util.function.Function<T, R>` in the standard library.

### 7. Type Erasure (Background Concept)

Java generics are a compile-time feature. At runtime, `Box<String>` and `Box<Integer>` are both just `Box`. The compiler inserts casts and checks for you, then erases the type information. This means:

- You cannot use `new T()` or `new T[]` inside a generic class.
- You cannot use `instanceof` with a parameterized type (e.g., `obj instanceof Box<String>`).
- All type safety guarantees are enforced before the program runs.

---

## Prerequisites

- **Java 11** or later (uses `List.of()` which was added in Java 9).
- No build tools, frameworks, or external libraries required.

## How to Run

```bash
# 1. Navigate to the project directory
cd "Java Generics"

# 2. Compile
javac GenericBox.java

# 3. Run
java GenericBox
```

You should see labeled output for all seven demos followed by a summary of key syntax.

## Suggested Classroom Exercises

1. **Break it on purpose** — Uncomment the intentionally broken lines (marked with `// COMPILE ERROR`) and observe the compiler messages.
2. **Add a new type** — Create a `Box<Boolean>`, store `true`, and retrieve it without casting.
3. **Lower-bounded wildcard** — Write a method `addNumbers(List<? super Integer> list)` that adds integers into a list of `Integer`, `Number`, or `Object`.
4. **Make Pair comparable** — Change `Pair<K, V>` so that pairs can be sorted by key when `K` implements `Comparable`.
5. **Generic stack** — Build a `Stack<T>` backed by an `ArrayList<T>` with `push`, `pop`, and `peek` methods.
