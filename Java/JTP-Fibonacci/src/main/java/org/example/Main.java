package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca una posición de Fibonacci (0-92):");
        if (!sc.hasNextInt()) {
            System.out.println("La posición debe ser un número entero.");
            return;
        }
        int position = sc.nextInt();
        if (position < 0 || position > 92) {
            System.out.println("La posición debe estar entre 0 y 92.");
            return;
        }
        System.out.println("Fibonacci en posición " + position + ": " + fibonacci(position));
    }

    static long fibonacci(int position) {
        if (position < 0 || position > 92) {
            throw new IllegalArgumentException("Position must be between 0 and 92");
        }
        if (position == 0) return 0;
        long previous = 0;
        long current = 1;
        for (int i = 1; i < position; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }
}
