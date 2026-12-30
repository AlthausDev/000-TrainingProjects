package org.example;

public class RegressionTest {
    public static void main(String[] args) {
        check(Main.anagrama("Roma", "amor")); check(Main.anagrama("áé", "éá")); check(!Main.anagrama("a", "á"));
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Regression check failed");
    }
}
