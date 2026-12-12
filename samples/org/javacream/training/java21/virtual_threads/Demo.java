package org.javacream.training.java21.virtual_threads;

/** Minimales Beispiel: Virtual Threads. */
public class Demo {
    public static void main(String[] args) throws Exception {
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) { System.out.println(executor.submit(() -> Thread.currentThread().isVirtual()).get()); }
    }
}
