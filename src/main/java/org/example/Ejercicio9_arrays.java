package org.example;

import java.util.Arrays;

public class Ejercicio9_arrays {

    static void main() {

        String frase = "Hola, me llamo martin";
        frase = frase.replace(",","");
        String palabras [] = frase.split("");
        System.out.println(Arrays.toString(palabras));

        String gran_palabra = "";

        for (int i = 0; i < palabras.length; i++) {
            if (gran_palabra.length() < palabras[i].length()){
                gran_palabra = palabras[i];
            }
        }
        System.out.println(gran_palabra);

        int numeritos[] = {1,4,3,6,2};
        int comodin = numeritos[0];
        for (int i = 0; i < numeritos.length; i++) {
            if (comodin > numeritos[i]){
                comodin = numeritos[i];
            }
        }
        System.out.println(comodin);
    }
}
