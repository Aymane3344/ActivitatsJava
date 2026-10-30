package Funcions;

import java.util.Scanner;

public class ImprimirNumerosEntreAiB {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();
        imprimir(a,b);
    }

    public static void imprimir(int a, int b){
        for (int i=a; i<=b; i=i+1){
            System.out.println(i);
        }

    }
}
