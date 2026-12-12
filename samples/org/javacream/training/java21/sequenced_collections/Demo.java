package org.javacream.training.java21.sequenced_collections;

/** Minimales Beispiel: Sequenced Collections. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var values = new java.util.ArrayList<>(java.util.List.of("A", "B", "C"));
        System.out.println(values.getFirst() + " / " + values.reversed());
    }
}
