package org.javacream.data;

import java.util.Map;

public class Application {
    public static void main(String[] args) {
        var p1 = new Person("Schneider", "Hannah", 72.3);
        var p2 = new Person("Schneider", "Hannah", 72.3);
        System.out.println(p1);
        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));
        System.out.println(Person.peopleCreateCounter());
    }
}
