package org.javacream.training.java8.default_und_statische_interface_methoden;

public class Demo {
    interface Greeter {
        default String greet(String name) { return prefix() + name; }
        static String prefix() { return "Hallo, "; }
    }
    public static void main(String[] args) {
        Greeter greeter = new Greeter() {};
        System.out.println(greeter.greet("Java 8"));
        System.out.println(Greeter.prefix());
    }
}
