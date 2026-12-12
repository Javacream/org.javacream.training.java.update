package org.javacream.training.java8.collection_erweiterungen_foreach_removeif_computeifabsent;

/** Minimales Beispiel: Collection-Erweiterungen: forEach, removeIf, computeIfAbsent. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.Map<String,Integer> counts = new java.util.HashMap<String,Integer>();
        counts.computeIfAbsent("java", k -> k.length());
        System.out.println(counts);
    }
}
