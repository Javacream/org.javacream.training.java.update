package org.javacream.training.java25.stream_gatherers;

/** Minimales Beispiel: Stream Gatherers. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.stream.Stream.of(1,2,3,4,5).gather(java.util.stream.Gatherers.windowFixed(2)).toList());
    }
}
