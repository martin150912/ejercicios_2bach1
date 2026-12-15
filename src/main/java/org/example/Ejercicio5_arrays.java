package org.example;

public class Ejercicio5_arrays {

    static void main() {

        int numeritos[] = {2,3,4,1,5};
        int patos_mareados[] = new int[numeritos.length];

        for (int i = 0; i < numeritos.length; i++){
            patos_mareados [i+1] = numeritos [i];
        }
    }
}
