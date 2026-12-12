package org.javacream.interfaces;

public class Application {
    public static void main(String[] args) {
        Person p = new Person("München,Marienplatz");
        System.out.println(p.getAddress());
        System.out.println(p.getNormalizedAddress());
        System.out.println(p.validateAddress());


        Company c = new Company("d,a");
        System.out.println(c.getAddress());
        System.out.println(c.getNormalizedAddress());
        System.out.println(c.validateAddress());
    }


}
