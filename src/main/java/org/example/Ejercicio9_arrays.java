package org.example;

import java.util.Arrays;

public class Ejercicio9_arrays {

    static void main() {

        String frase = "Hola, me llamo martin";
        frase = frase.replace(",","");
        String palabras [] = frase.split("");
        System.out.println(Arrays.toString(palabras));

        for (int i = 0; i < palabras.length; i++) {


        }
    }
}
