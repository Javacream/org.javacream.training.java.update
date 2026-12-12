package org.javacream.data.todo;

public record Person(String lastname, String firstname, Integer height, Double weight, Address address) implements Comparable<Person>, Addressable{
    @Override
    public int compareTo(Person p) {
        return this.lastname.compareTo(p.lastname);
    }
}
