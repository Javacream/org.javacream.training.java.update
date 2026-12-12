package org.javacream.training.java17.collectors_teeing;

/** Minimales Beispiel: Collectors.teeing. */
public class Demo {
    public static void main(String[] args) throws Exception {
        String result = java.util.stream.Stream.of(1,2,3).collect(java.util.stream.Collectors.teeing(java.util.stream.Collectors.counting(), java.util.stream.Collectors.summingInt(Integer::intValue), (count,sum) -> count + ":" + sum));
        System.out.println(result);
    }
}
