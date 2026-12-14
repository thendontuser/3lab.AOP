package ru.thendont;

public interface Calculator {

    int getSum(int a, int b);

    int getSum(int a, int b, int c);

    int getMultiplication(int a, int b);

    void logOnly(String message);

    int divide(int a, int b);
}