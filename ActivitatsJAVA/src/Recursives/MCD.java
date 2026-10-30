package Recursives;

import java.util.Scanner;

public class MCD {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();
        System.out.printf("El MCD de %d i %d és %d", a,b,MaxCD(a,b));
        System.out.printf("\nEl MCD de %d i %d és %d", a,b,MaxCDR(a,b));
    }
    public static int MaxCD(int a, int b){
        int m = minim(a,b);
        while (a%m!= 0 || b%m!=0){
            m--;
        }
        return m;
    }
    public static int minim(int a, int b){
        return (a<b)?a:b;
    }
    public static int maxim(int a, int b){
        return (a>b)?a:b;
    }
    public static int MaxCDR(int a, int b){
        int maxAB =maxim(a,b);
        int minAb = minim(a,b);
        int restaAB = maxAB%minAb;
        if (restaAB==0){
            return minAb;
        }
        else {
            return MaxCDR(minAb, restaAB);
        }
    }
}
