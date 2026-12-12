package org.javacream.training.java11.var_in_lambda_parametern;

/** Minimales Beispiel: var in Lambda-Parametern. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.util.function.Function<String,Integer> length = (var s) -> s.length();
        System.out.println(length.apply("Java"));
    }
}
