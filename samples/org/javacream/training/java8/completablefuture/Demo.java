package org.javacream.training.java8.completablefuture;

/** Minimales Beispiel: CompletableFuture. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.concurrent.CompletableFuture.supplyAsync(() -> 21).thenApply(n -> n * 2).join());
    }
}
