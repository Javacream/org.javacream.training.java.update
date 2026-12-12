package org.javacream.classhierarchy.presentation;

public sealed interface Operation permits Minus, Plus{
    double calculate(double n1, double n2);
}
