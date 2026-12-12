package org.javacream.training.java25.foreign_function_memory_api;

/** Minimales Beispiel: Foreign Function & Memory API. */
public class Demo {
    public static void main(String[] args) throws Exception {
        try (var arena = java.lang.foreign.Arena.ofConfined()) { var segment = arena.allocate(4); segment.set(java.lang.foreign.ValueLayout.JAVA_INT, 0, 42); System.out.println(segment.get(java.lang.foreign.ValueLayout.JAVA_INT, 0)); }
    }
}
