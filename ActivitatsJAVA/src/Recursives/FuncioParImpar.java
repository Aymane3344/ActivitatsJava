package Recursives;

import java.util.Scanner;

public class FuncioParImpar {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n= input.nextInt();
        System.out.print("N2: ");
        int n2= input.nextInt();
        System.out.printf("\n%d és par: %b", n, Par(n));
        System.out.printf("\n%d és impar: %b", n2, impar(n2));
    }

    public static boolean Par(int n){
        if (n==0){
            return true;
        }
        else{
            return impar(n-1);
        }
    }
    public static boolean impar(int n){
        if (n==0){
            return false;
        }
        else{
            return Par(n-1);
        }
    }

}

