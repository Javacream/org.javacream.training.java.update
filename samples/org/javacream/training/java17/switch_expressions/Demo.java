package org.javacream.training.java17.switch_expressions;

/** Minimales Beispiel: Switch Expressions. */
public class Demo {
    public static void main(String[] args) throws Exception {
        int month = 2; String season = switch (month) { case 12,1,2 -> "Winter"; default -> "Andere"; };
        System.out.println(season);
    }
}
