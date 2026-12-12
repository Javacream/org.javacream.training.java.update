package org.javacream.training.java11.diamond_operator_in_anonymen_klassen;

/** Minimales Beispiel: Diamond Operator in anonymen Klassen. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.function.Supplier<java.util.List<String>> s = new java.util.function.Supplier<>() { public java.util.List<String> get() { return java.util.List.of("A"); } };
        System.out.println(s.get());
    }
}
