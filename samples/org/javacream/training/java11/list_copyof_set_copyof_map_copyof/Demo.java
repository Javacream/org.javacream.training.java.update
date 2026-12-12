package org.javacream.training.java11.list_copyof_set_copyof_map_copyof;

/** Minimales Beispiel: List.copyOf, Set.copyOf, Map.copyOf. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var original = new java.util.ArrayList<>(java.util.List.of("A"));
        var copy = java.util.List.copyOf(original); original.add("B");
        System.out.println(copy);
    }
}
