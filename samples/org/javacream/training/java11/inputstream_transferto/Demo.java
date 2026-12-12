package org.javacream.training.java11.inputstream_transferto;

/** Minimales Beispiel: InputStream.transferTo. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var in = new java.io.ByteArrayInputStream("Hallo".getBytes());
        var out = new java.io.ByteArrayOutputStream(); in.transferTo(out);
        System.out.println(out.toString());
    }
}
