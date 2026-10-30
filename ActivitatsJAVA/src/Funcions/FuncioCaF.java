package Funcions;

import java.util.Scanner;

public class FuncioCaF {


    static void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("C: ");
        int c = input.nextInt();


        System.out.printf("La temperatura de C a F és: %f", ConversioCaF(c));

    }

    public static float ConversioCaF(float c) {
        return c * 9 / 5 + 32;
    }
}

