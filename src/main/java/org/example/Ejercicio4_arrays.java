package org.example;

import java.util.Arrays;

public class Ejercicio4_arrays {

    static void main() {

        int numeritos[] = {2,3,4,1,5};
        int profenum[] = new int[numeritos.length-1];

        int posicion_eliminada = 2;
        int contador = 0;

        for (int i = 0; i < numeritos.length; i++){
            if (i != posicion_eliminada){
                profenum[contador] = numeritos[i];
                contador = contador +1;
            }
        }
        System.out.println(Arrays.toString(profenum));
    }
}
