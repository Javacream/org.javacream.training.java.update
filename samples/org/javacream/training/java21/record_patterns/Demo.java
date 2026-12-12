package org.javacream.training.java21.record_patterns;

/** Minimales Beispiel: Record Patterns. */
public class Demo {
    public static void main(String[] args) throws Exception {
        record Point(int x, int y) {}
        Object o = new Point(2, 3); if (o instanceof Point(int x, int y)) System.out.println(x + y);
    }
}
