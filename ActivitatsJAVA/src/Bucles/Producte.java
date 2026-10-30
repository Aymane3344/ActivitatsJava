package Bucles;

import java.util.Scanner;

public class Producte {
    static void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();

        int p = 0;
        int i =1;
        while (i<=b){
            p = p+a;
            i = i+1;
        }
        System.out.println("el producte de " + a + " per " + b+ " és " + p);
    }
}
