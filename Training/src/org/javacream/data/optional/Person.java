package org.javacream.data.optional;

import java.util.Optional;

public record Person (String lastname, String firstname, Optional<Integer> height, Optional<Double> weight){
    public Person(String lastname, String firstname){
        var height = Optional.<Integer>empty();
        var weight = Optional.<Double>empty();
        this(lastname, firstname, height, weight);
    }

}
