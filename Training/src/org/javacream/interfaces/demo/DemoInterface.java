package org.javacream.interfaces.demo;


public interface DemoInterface {
    default void java8(){
        System.out.println("in java8 DemoInterface");
    }

    private void java11(){
        System.out.println("in private java11 DemoInterface");

    }
}
