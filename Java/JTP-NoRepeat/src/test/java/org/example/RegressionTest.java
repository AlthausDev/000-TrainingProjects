package org.example;

public class RegressionTest {
    public static void main(String[] args) {
        check(Main.noRepetidos("aabbc").equals("c")); check(Main.noRepetidos("😀a😀").equals("a")); check(Main.noRepetidos("aa").equals("No hay caracteres no repetidos"));
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("Regression check failed");
    }
}
