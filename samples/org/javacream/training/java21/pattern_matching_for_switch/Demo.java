package org.javacream.training.java21.pattern_matching_for_switch;

/** Minimales Beispiel: Pattern Matching for switch. */
public class Demo {
    public static void main(String[] args) throws Exception {
        Object o = 42; String result = switch (o) { case Integer n -> "int " + n; case String s -> s; default -> "?"; };
        System.out.println(result);
    }
}
