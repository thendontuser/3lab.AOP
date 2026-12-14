package ru.thendont;

public class CalculatorImpl implements Calculator {

    @Log
    @Override
    public int getSum(int a, int b) {
        return a + b;
    }

    @Log
    @Override
    public int getSum(int a, int b, int c) {
        return a + b + c;
    }

    @Log
    @Override
    public int getMultiplication(int a, int b) {
        return a * b;
    }

    @Override
    public void logOnly(String message) {
        System.out.println("logOnly executed: " + message);
    }

    @Log
    @Override
    public int divide(int a, int b) {
        if (b == 0)
            throw new IllegalArgumentException("Division by zero");
        return a / b;
    }
}