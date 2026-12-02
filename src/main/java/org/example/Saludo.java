package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Saludo {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String[] v = br.readLine().split(" ");
        int numeritos = Integer.parseInt(v[0]);
        int numerotes = Integer.parseInt(v[1]);

        for (int i = 0; i < numeritos; i++) {
            System.out.println("Hola OICV");
        }

        if (numerotes == 0){

            for (int i = 0; i < numeritos; i++) {
                System.out.println("Hola OICV");
            }

        }else {

        }

    }
}





