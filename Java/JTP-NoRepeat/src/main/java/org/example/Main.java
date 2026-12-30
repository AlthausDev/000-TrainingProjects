package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca una cadena de caracteres");
        System.out.println(noRepetidos(sc.nextLine()));
    }

    static String noRepetidos(String palabra) {
        Map<Integer, Integer> counts = new HashMap<>();
        palabra.codePoints().forEach(cp -> counts.merge(cp, 1, Integer::sum));
        int first = palabra.codePoints().filter(cp -> counts.get(cp) == 1).findFirst().orElse(-1);
        return first == -1 ? "No hay caracteres no repetidos" : new String(Character.toChars(first));
    }
}
