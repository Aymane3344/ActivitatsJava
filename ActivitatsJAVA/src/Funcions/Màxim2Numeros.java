package Funcions;

import java.util.Scanner;

public class Màxim2Numeros {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b= input.nextInt();
        System.out.printf("El màxim de %d i %d és: %d", a, b, Maxim(a,b));

    }

    public static int Maxim(int a, int b){
        return a>b? a:b;
    }
}
