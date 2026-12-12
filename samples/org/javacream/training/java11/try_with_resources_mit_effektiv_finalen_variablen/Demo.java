package org.javacream.training.java11.try_with_resources_mit_effektiv_finalen_variablen;

/** Minimales Beispiel: Try-with-Resources mit effektiv finalen Variablen. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var input = new java.io.ByteArrayInputStream(new byte[]{65});
        try (input) { System.out.println(input.read()); }
    }
}
