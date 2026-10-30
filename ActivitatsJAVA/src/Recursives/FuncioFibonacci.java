package Recursives;

import java.util.Scanner;

public class FuncioFibonacci {

    static void main() {
        Scanner input =new Scanner(System.in);
        System.out.print("N: ");
        int n= input.nextInt();
        System.out.printf("Fibonacci de %d és %d.",n, fibo(n));
    }

    public static int fibo(int n){
        if (n==0||n==1){
            return 1;
        }
        else{
            return fibo(n-2)+fibo(n-1);
        }
    }
}
