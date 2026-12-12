package org.javacream.training.java11.local_variable_type_inference_var;

/** Minimales Beispiel: Local Variable Type Inference (var). */
public class Demo {
    public static void main(String[] args) throws Exception {
        var value = java.util.List.of("Java", "11");
        System.out.println(value);
    }
}
