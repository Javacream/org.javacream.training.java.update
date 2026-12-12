package org.javacream.training.java17.hexformat;

/** Minimales Beispiel: HexFormat. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.HexFormat.of().formatHex(new byte[]{1, 2, 15}));
    }
}
