package org.example;

import java.util.Scanner;
import java.util.Locale;
import java.text.Normalizer;

public class Main {

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca una frase");
        System.out.println(esPalindromo(sc.nextLine()));
    }

    static boolean esPalindromo(String s) {

        s = normalize(s);
        return s.contentEquals(new StringBuilder(s).reverse());
    }
    private static String normalize(String value) {
        return Normalizer.normalize(value.toLowerCase(Locale.ROOT), Normalizer.Form.NFC)
                .replaceAll("[^\\p{L}]", "");
    }
}
