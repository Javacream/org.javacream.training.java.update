package org.javacream.classhierarchy.presentation;

public non-sealed class Minus implements  Operation{
    @Override
    public double calculate(double n1, double n2) {
        return n1 - n2;
    }
}
