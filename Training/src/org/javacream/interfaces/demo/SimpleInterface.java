package org.javacream.interfaces.demo;

public interface SimpleInterface {
    public default void doSomething(){
        System.out.println("Doing something");
    }
}
