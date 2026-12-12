package org.javacream.training.java11.stream_takewhile_dropwhile_ofnullable;

/** Minimales Beispiel: Stream: takeWhile, dropWhile, ofNullable. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.stream.Stream.of(1,2,3,4).takeWhile(n -> n < 3).collect(java.util.stream.Collectors.toList()));
    }
}
