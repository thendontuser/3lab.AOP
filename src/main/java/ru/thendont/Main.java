package ru.thendont;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new CalculatorImpl();

        System.out.println("=== Direct call (no proxy) ===");
        int first = calculator.getSum(5, 7);
        System.out.println("result = " + first);

        System.out.println("\n=== Calls through proxy ===");
        Calculator loggedCalculator = LoggingProxy.createProxy(new CalculatorImpl());

        int second = loggedCalculator.getSum(5, 7);
        System.out.println("getSum(5, 7) = " + second);

        int third = loggedCalculator.getSum(5, 7, 9);
        System.out.println("getSum(5, 7, 9) = " + third);

        int fourth = loggedCalculator.getMultiplication(5, 7);
        System.out.println("getMultiplication(5, 7) = " + fourth);

        loggedCalculator.logOnly("hello");
        System.out.println("logOnly completed (no log line expected above)");

        System.out.println("\n=== Exception propagation ===");
        try {
            loggedCalculator.divide(10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        int div = loggedCalculator.divide(10, 2);
        System.out.println("divide(10, 2) = " + div);
    }
}