package org.javacream.training.java8.java_util_function;

/** Minimales Beispiel: java.util.function. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.function.Function<String,Integer> length = String::length;
        System.out.println(length.apply("Java"));
    }
}
