package org.javacream.classhierarchy.presentation;

public sealed class Plus implements  Operation permits SpecialPlus {
    @Override
    public double calculate(double n1, double n2) {
        return n1 + n2;
    }
}
