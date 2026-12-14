package org.example;

import java.util.Arrays;

public class Ejercicio2_arrays {

    public static void main(String[] args) {

        int numeritos[] = {2,3,4,1,5};
        System.out.println(Arrays.toString(numeritos));
        int profenum[] = new int[numeritos.length];

        for (int i = 0; i < numeritos.length; i++){

            profenum[numeritos.length-1-i] = numeritos[i];

        }
        System.out.println(Arrays.toString(profenum));

    }
}
