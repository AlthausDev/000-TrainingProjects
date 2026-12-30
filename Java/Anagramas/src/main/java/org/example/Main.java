package org.example;

import java.util.Scanner;
import java.util.Locale;
import java.text.Normalizer;

public class Main {

    



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca la primera palabra");
        String palabra1 = sc.nextLine();
        System.out.println("Introduzca la segunda palabra");
        String palabra2 = sc.nextLine();

        System.out.println(anagrama(palabra1, palabra2));
    }

    static boolean anagrama(String palabra1, String palabra2) {

        String filtro1 = normalize(palabra1);
        String filtro2 = normalize(palabra2);

        if (filtro1.length() != filtro2.length()) {
            return false;
        }

        char[] arr1 = filtro1.toCharArray();
        char[] arr2 = filtro2.toCharArray();

        java.util.Arrays.sort(arr1);
        java.util.Arrays.sort(arr2);

        return java.util.Arrays.equals(arr1, arr2);
    }

    private static String normalize(String value) {
        return Normalizer.normalize(value.toLowerCase(Locale.ROOT), Normalizer.Form.NFC)
                .replaceAll("[^\\p{L}]", "");
    }
}
