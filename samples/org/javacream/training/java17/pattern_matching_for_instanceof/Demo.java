package org.javacream.training.java17.pattern_matching_for_instanceof;

/** Minimales Beispiel: Pattern Matching for instanceof. */
public class Demo {
    public static void main(String[] args) throws Exception {
        Object value = "Java";
        if (value instanceof String text) System.out.println(text.length());
    }
}
