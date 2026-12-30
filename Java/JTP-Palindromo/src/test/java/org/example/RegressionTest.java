package org.example;

public class RegressionTest {
    public static void main(String[] args) {
        check(Main.esPalindromo("Anita lava la tina")); check(Main.esPalindromo("Ábá")); check(!Main.esPalindromo("áb"));
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Regression check failed");
    }
}
