package Recursives;

import java.util.Scanner;

public class ProducteAB {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();
        System.out.print("");
        System.out.printf("El producte de %d i %d és: %d", a,b,Producte(a,b));
        System.out.printf("\nEl producte de %d i %d és: %d", a,b,ProducteR(a,b));
    }

    public static int Producte(int a, int b){
        int p=1;
        while (b>=1){
            p=p+a;
            b--;
        }
        return p;
    }
    public static int ProducteR(int a, int b){
        if (b==1){
            return a;
        }
        else {
            return a+ProducteR(a,b-1);
        }
    }
}
