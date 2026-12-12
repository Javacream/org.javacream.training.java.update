package org.javacream.training.java8.lambda_expressions;

/** Minimales Beispiel: Lambda Expressions. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.List<String> names = java.util.Arrays.asList("Ada", "Bob");
        names.forEach(name -> System.out.println(name.toUpperCase()));
    }
}
