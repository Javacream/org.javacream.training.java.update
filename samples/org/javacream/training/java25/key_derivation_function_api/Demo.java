package org.javacream.training.java25.key_derivation_function_api;

/** Minimales Beispiel: Key Derivation Function API. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(javax.crypto.KDF.getInstance("HKDF-SHA256").getAlgorithm());
    }
}
