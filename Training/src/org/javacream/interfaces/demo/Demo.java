package org.javacream.interfaces.demo;

public interface Demo {
    default String demo(){
        return "OK";
    }

    default String getNormalizedAddress(){
        return "DEMO NORMALIZED";
    }
}
