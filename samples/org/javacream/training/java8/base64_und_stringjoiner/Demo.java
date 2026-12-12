package org.javacream.training.java8.base64_und_stringjoiner;

/** Minimales Beispiel: Base64 und StringJoiner. */
public class Demo {
    public static void main(String[] args) throws Exception {
        String encoded = java.util.Base64.getEncoder().encodeToString("Java".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println(encoded);
        System.out.println(new java.util.StringJoiner(", ").add("A").add("B"));
    }
}
