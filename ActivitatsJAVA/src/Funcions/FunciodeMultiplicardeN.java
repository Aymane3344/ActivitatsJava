package Funcions;

import java.util.Scanner;

public class FunciodeMultiplicardeN {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n = input.nextInt();
        TaulaMultiplicarnumero(n);

    }
    public static void TaulaMultiplicarnumero(int n){

        for (int i=1; i<=10; i++){
            System.out.println(n+"x"+i+"="+n*i);
        }

    }
}
