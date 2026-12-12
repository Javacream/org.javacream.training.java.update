package org.javacream.training.java17.randomgenerator_api;

/** Minimales Beispiel: RandomGenerator API. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var random = java.util.random.RandomGenerator.of("L64X128MixRandom");
        System.out.println(random.nextInt(10));
    }
}
