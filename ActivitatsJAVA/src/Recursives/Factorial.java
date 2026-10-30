package Recursives;

import java.util.Scanner;

public class Factorial {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n= input.nextInt();
        System.out.printf("El factorial de %d és %d", n, factorial(n));
        System.out.printf("\nEl factorial recesiu de %d és %d", n, factorialR(n));



    }
    public static int factorial(int n){
        int f =1;
        while(n>1){
            f=f*n;
            System.out.println("F: "+f);
            n=n-1;
        }
        return f;
    }
    public static int factorialR(int n){
        if (n==0){
            return 1; //cas base (sabem la solució de 0!= 1)
        }
        else{
            return n *factorialR(n-1); // cas recursiu
        }
    }

}
