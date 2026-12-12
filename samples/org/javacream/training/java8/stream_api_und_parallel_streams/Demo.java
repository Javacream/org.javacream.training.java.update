package org.javacream.training.java8.stream_api_und_parallel_streams;

/** Minimales Beispiel: Stream API und Parallel Streams. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.stream.IntStream.rangeClosed(1, 10).parallel().filter(n -> n % 2 == 0).sum());
    }
}
