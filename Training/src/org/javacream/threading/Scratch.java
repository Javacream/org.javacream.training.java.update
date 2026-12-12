package org.javacream.threading;

import java.util.concurrent.Executors;

public class Scratch {
    public static void main(String[] args) {
        Thread.startVirtualThread(() -> System.out.println("executed"));
        Executors.newVirtualThreadPerTaskExecutor();
    }

}
