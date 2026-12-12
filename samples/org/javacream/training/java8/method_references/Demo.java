package org.javacream.training.java8.method_references;

/** Minimales Beispiel: Method References. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.Arrays.asList("Ada", "Bob").forEach(System.out::println);
    }
}
