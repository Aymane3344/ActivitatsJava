package Recursives;

import java.util.Scanner;

public class Potencia {

    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.print("B: ");
        int b = input.nextInt();
        System.out.print("E: ");
        int e = input.nextInt();
        System.out.printf("%d elevat a %d és %d.", b,e,POtencia(b,e));
        System.out.printf(" \n%d elevat a %d és %d.", b,e,POtencia2(b,e));

    }

    public static int POtencia(int b, int e) {
        if (e == 0) {
            return 1;
        }
        else{
            return b*POtencia(b, e-1);
        }

    }
    public static int POtencia2(int b, int e) {
        if (e == 0) {
            return 1;
        }
        else if (e%2==0){
            return POtencia2(b, e/2)*POtencia2(b, e/2);

        }
        else {
            return POtencia2(b, e / 2) * POtencia2(b, e / 2) * b;
        }
    }
}
