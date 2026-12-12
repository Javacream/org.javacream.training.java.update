package org.javacream.training.java11.optional_ifpresentorelse_or_stream;

/** Minimales Beispiel: Optional: ifPresentOrElse, or, stream. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.Optional.of("Java").map(String::length).orElse(0));
    }
}
