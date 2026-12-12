package org.javacream.training.java11.completablefuture_ortimeout_und_completeontimeout;

/** Minimales Beispiel: CompletableFuture.orTimeout und completeOnTimeout. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.concurrent.CompletableFuture.supplyAsync(() -> 21).thenApply(n -> n * 2).join());
    }
}
