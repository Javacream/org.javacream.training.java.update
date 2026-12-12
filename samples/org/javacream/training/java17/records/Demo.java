package org.javacream.training.java17.records;

/** Minimales Beispiel: Records. */
public class Demo {
    public static void main(String[] args) throws Exception {
        record Person(String name, int age) {}
        System.out.println(new Person("Ada", 37));
    }
}
