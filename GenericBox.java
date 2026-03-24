/**
 * ============================================================
 *  Java Generics - Classroom Example
 * ============================================================
 *
 *  This file walks through generics from the ground up:
 *    1. The problem generics solve (type safety)
 *    2. A simple generic class
 *    3. Generic methods
 *    4. Bounded type parameters
 *    5. Wildcards
 *    6. A practical generic data structure (Pair)
 *
 *  Compile & run:
 *      javac GenericBox.java && java GenericBox
 * ============================================================
 */

// ─────────────────────────────────────────────
//  1. WITHOUT GENERICS — the old, unsafe way
// ─────────────────────────────────────────────

class UnsafeBox {
    private Object item;

    public void put(Object item) { this.item = item; }
    public Object get()          { return item; }
}

// ─────────────────────────────────────────────
//  2. WITH GENERICS — type-safe at compile time
// ─────────────────────────────────────────────

class Box<T> {
    private T item;

    public void put(T item) { this.item = item; }
    public T get()          { return item; }

    @Override
    public String toString() {
        return "Box[" + item + "]";
    }
}

// ─────────────────────────────────────────────
//  3. BOUNDED TYPE PARAMETER
//     T must be a Number (Integer, Double, etc.)
// ─────────────────────────────────────────────

class MathBox<T extends Number> {
    private T value;

    public MathBox(T value) { this.value = value; }

    public double doubleValue() {
        return value.doubleValue();   // safe — T is guaranteed to be a Number
    }

    public boolean isGreaterThan(MathBox<? extends Number> other) {
        return this.doubleValue() > other.doubleValue();
    }

    @Override
    public String toString() {
        return "MathBox[" + value + "]";
    }
}

// ─────────────────────────────────────────────
//  4. GENERIC PAIR — a practical utility class
// ─────────────────────────────────────────────

class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey()   { return key; }
    public V getValue() { return value; }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}

// ─────────────────────────────────────────────
//  5. GENERIC INTERFACE + IMPLEMENTATION
// ─────────────────────────────────────────────

interface Transformer<T, R> {
    R transform(T input);
}

class UpperCaseTransformer implements Transformer<String, String> {
    @Override
    public String transform(String input) {
        return input.toUpperCase();
    }
}

class StringLengthTransformer implements Transformer<String, Integer> {
    @Override
    public String toString() { return "StringLengthTransformer"; }

    @Override
    public Integer transform(String input) {
        return input.length();
    }
}

// ─────────────────────────────────────────────
//  MAIN — demonstrations and exercises
// ─────────────────────────────────────────────

public class GenericBox {

    // --- Generic method: works with any array type ---
    public static <T> void printArray(T[] items) {
        System.out.print("  [ ");
        for (T item : items) {
            System.out.print(item + " ");
        }
        System.out.println("]");
    }

    // --- Wildcard example: accepts Box of any type ---
    public static void printBox(Box<?> box) {
        System.out.println("  Box contains: " + box.get());
    }

    // --- Bounded wildcard: sums any list of Numbers ---
    public static double sumOfList(java.util.List<? extends Number> list) {
        double total = 0.0;
        for (Number n : list) {
            total += n.doubleValue();
        }
        return total;
    }

    // ─────────────────────────────────────────
    //  MAIN
    // ─────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" Java Generics — Classroom Demo");
        System.out.println("========================================\n");

        // ── Demo 1: The problem (no generics) ──
        System.out.println("--- 1. WITHOUT Generics (UnsafeBox) ---");
        UnsafeBox unsafeBox = new UnsafeBox();
        unsafeBox.put("Hello");
        // This compiles fine but crashes at runtime:
        // Integer num = (Integer) unsafeBox.get();  // ClassCastException!
        String s = (String) unsafeBox.get();         // Requires manual cast
        System.out.println("  Got: " + s);
        System.out.println("  Problem: must cast manually, no compile-time safety.\n");

        // ── Demo 2: Generic class ──
        System.out.println("--- 2. WITH Generics (Box<T>) ---");
        Box<String> stringBox = new Box<>();
        stringBox.put("Generics are great!");
        String msg = stringBox.get();                // No cast needed!
        System.out.println("  " + stringBox);

        Box<Integer> intBox = new Box<>();
        intBox.put(42);
        int value = intBox.get();                    // Auto-unboxing, no cast
        System.out.println("  " + intBox);
        // intBox.put("oops");  // COMPILE ERROR — caught early!
        System.out.println("  Benefit: compiler catches type mismatches.\n");

        // ── Demo 3: Generic method ──
        System.out.println("--- 3. Generic Method ---");
        Integer[] numbers = {1, 2, 3, 4, 5};
        String[] words = {"Java", "Generics", "Rock"};
        System.out.println("  Integer array:");
        printArray(numbers);
        System.out.println("  String array:");
        printArray(words);
        System.out.println();

        // ── Demo 4: Bounded type parameter ──
        System.out.println("--- 4. Bounded Type Parameter (MathBox<T extends Number>) ---");
        MathBox<Integer> intMath = new MathBox<>(10);
        MathBox<Double> doubleMath = new MathBox<>(3.14);
        System.out.println("  " + intMath + " as double: " + intMath.doubleValue());
        System.out.println("  " + doubleMath + " as double: " + doubleMath.doubleValue());
        System.out.println("  10 > 3.14? " + intMath.isGreaterThan(doubleMath));
        // MathBox<String> bad = new MathBox<>("hi");  // COMPILE ERROR — String is not a Number
        System.out.println();

        // ── Demo 5: Pair with two type parameters ──
        System.out.println("--- 5. Multiple Type Parameters (Pair<K, V>) ---");
        Pair<String, Integer> grade = new Pair<>("Alice", 95);
        Pair<Integer, Boolean> result = new Pair<>(404, false);
        System.out.println("  Student grade: " + grade);
        System.out.println("  HTTP result:   " + result);
        System.out.println();

        // ── Demo 6: Wildcards ──
        System.out.println("--- 6. Wildcards ---");
        System.out.println("  Unbounded wildcard (Box<?>):");
        printBox(stringBox);
        printBox(intBox);

        System.out.println("  Upper-bounded wildcard (List<? extends Number>):");
        java.util.List<Integer> ints = java.util.List.of(1, 2, 3, 4);
        java.util.List<Double> doubles = java.util.List.of(1.5, 2.5, 3.5);
        System.out.println("  Sum of ints:    " + sumOfList(ints));
        System.out.println("  Sum of doubles: " + sumOfList(doubles));
        System.out.println();

        // ── Demo 7: Generic interface ──
        System.out.println("--- 7. Generic Interface (Transformer<T, R>) ---");
        Transformer<String, String> toUpper = new UpperCaseTransformer();
        Transformer<String, Integer> toLength = new StringLengthTransformer();
        System.out.println("  toUpper(\"hello\"): " + toUpper.transform("hello"));
        System.out.println("  toLength(\"hello\"): " + toLength.transform("hello"));
        System.out.println();

        // ── Summary ──
        System.out.println("========================================");
        System.out.println(" Key Takeaways:");
        System.out.println("  - Box<T>          : type parameter");
        System.out.println("  - <T extends X>   : bounded type");
        System.out.println("  - <?>             : unbounded wildcard");
        System.out.println("  - <? extends X>   : upper-bounded wildcard");
        System.out.println("  - <? super X>     : lower-bounded wildcard");
        System.out.println("  - Pair<K, V>      : multiple type params");
        System.out.println("  - Transformer<T,R>: generic interface");
        System.out.println("========================================");
    }
}
