package org.javacream.training.java21.key_encapsulation_mechanism_api;

/** Minimales Beispiel: Key Encapsulation Mechanism API. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(javax.crypto.KEM.getInstance("DHKEM").getAlgorithm());
    }
}
