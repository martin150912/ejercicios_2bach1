package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Saludo {

    static void main() throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String[] v = br.readLine().split(" ");
        int numeritos = Integer.parseInt(v[0]);

        for (int i = 0; i < numeritos; i++){
            System.out.println("Hola OICV");
        }

    }
}





