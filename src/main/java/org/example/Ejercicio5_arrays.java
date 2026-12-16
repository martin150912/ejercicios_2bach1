package org.example;

import java.util.Arrays;

public class Ejercicio5_arrays {

    static void main() {

        int numeritos[] = {2,3,4,1,5};
        int patos_mareados[] = new int[numeritos.length];

        for (int i = 0; i < numeritos.length; i++){
            patos_mareados [i+1] = numeritos [i];

            if ((numeritos.length-1) == i){
                patos_mareados[0] = numeritos[i];
            }else{
                patos_mareados[i+1] = numeritos[i];
            }
        }
        System.out.println(Arrays.toString(numeritos));
        System.out.println(Arrays.toString(patos_mareados));
    }
}
