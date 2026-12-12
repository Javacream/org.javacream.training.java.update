package org.javacream.training.java25.post_quantum_cryptography_ml_kem_und_ml_dsa;

/** Minimales Beispiel: Post-Quantum Cryptography: ML-KEM und ML-DSA. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.security.KeyPairGenerator.getInstance("ML-DSA").getAlgorithm());
    }
}
