package org.javacream.training.java11.predicate_not;

/** Minimales Beispiel: Predicate.not. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.stream.Stream.of("", "Java").filter(java.util.function.Predicate.not(String::isBlank)).collect(java.util.stream.Collectors.toList()));
    }
}
