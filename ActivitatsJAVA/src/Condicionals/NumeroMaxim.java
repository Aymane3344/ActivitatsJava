package Condicionals;

import java.util.Scanner;

public class NumeroMaxim {

    static void main() {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter A:");
        int a = input.nextInt();

        System.out.print("Enter B:");
        int b = input.nextInt();

        if(a>b){
            System.out.println("Màxim : " + a);

        }
        else {
            System.out.println("Màxim: " + b);
        }
    }
}
