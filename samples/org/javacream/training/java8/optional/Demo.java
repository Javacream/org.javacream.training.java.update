package org.javacream.training.java8.optional;

/** Minimales Beispiel: Optional. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.Optional.of("Java").map(String::length).orElse(0));
    }
}
