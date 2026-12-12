package org.javacream.data.todo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Application {

    public static void main(String[] args) {
        var a1 = new Address("München", "Marienplatz");
        var a2 = new Address("Berlin", "Alexanderplatz");
        var p1 = new Person("Sawitzki", "Rainer", 183, 75.5, a1);
        var p2 = new Person("Musterperson", "Andrea", 177, 55.5, a2);
        var p3 = new Person("Eg", "Al", 188, 95.5, a1);

        var people = List.of(p1, p2, p3);
        System.out.println(people.stream().sorted().collect(Collectors.toList()));


    }
}
