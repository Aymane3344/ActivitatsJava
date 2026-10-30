package sequencials;

import java.util.Scanner;

public class Suma1 {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Escribe A:");
        int a = input.nextByte();
        System.out.print("Escribe B:");
        int b = input.nextByte();
        System.out.print("Zaka es:");
        int suma = a + b;
        System.out.println(suma);
    }

}
