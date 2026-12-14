package org.example;

public class Ejercicio3_arrays {

    static void main(String[] args) {

        int numeritos[] = {2,3,4,1,5,8,9,2,2,4};

        int contador = 0;

        for (int i = 0; i < numeritos.length; i++){

            if (numeritos[i] == 2){
                contador++;

            }
        }

        System.out.println("El número 2 aparece: " + contador + " veces");

    }
}
