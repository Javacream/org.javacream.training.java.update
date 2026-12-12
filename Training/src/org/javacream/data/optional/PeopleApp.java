package org.javacream.data.optional;

import java.util.Optional;

public class PeopleApp {
    static void main() {
        var p1 = new Person("Meier", "Hannah", Optional.of(176), Optional.of(56.8));
        var p2 = new Person("Mustermann", "Hans");
        System.out.println(p1);
        System.out.println(p2);

    }
}
