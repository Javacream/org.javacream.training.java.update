package org.javacream.training.java8.functional_interfaces;

/** Minimales Beispiel: Functional Interfaces. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.function.Predicate<String> longName = s -> s.length() > 3;
        System.out.println(longName.test("Java"));
    }
}
