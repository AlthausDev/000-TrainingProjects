package org.example;

public class RegressionTest {
    public static void main(String[] args) {
        check(Main.fibonacci(0) == 0); check(Main.fibonacci(10) == 55); check(Main.fibonacci(92) == 7540113804746346429L);
        try { Main.fibonacci(93); throw new AssertionError("overflow accepted"); } catch (IllegalArgumentException expected) {}
        try { Main.fibonacci(-1); throw new AssertionError("negative accepted"); } catch (IllegalArgumentException expected) {}
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Regression check failed");
    }
}
