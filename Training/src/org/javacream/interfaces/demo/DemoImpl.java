package org.javacream.interfaces.demo;

public class DemoImpl implements DemoInterface, DemoInterface2{
    public static void main(String[] args) {
        var app = new DemoImpl();
        app.java8();
    }

    @Override
    public void java8() {
        DemoInterface.super.java8();
        DemoInterface2.super.java8();
    }
}