package org.javacream;

import java.util.ArrayList;
import java.util.List;

record Person(String lastname, String firstname) {
    private static String demo = "Hugo";
    public String sayHello(){
        return "Hello, my name is " + this.lastname + " " + this.firstname;

    }
    // Default-Konstruktor
    Person{
        System.out.println("constructing...");
    }
    static {}

    public String firstname(){
        return this.firstname;
    }
}


public class PeopleApp {
    public static void main(String[] args) {
        var p1 = new Person("John", "Doe");
        var p2 = new Person("Jane", "Doe");
        var p3 = new Person("John", "Doe");
        System.out.println(p1.equals(p3));
        System.out.println(p2.firstname());
    }
}
