package Bucles;

import java.util.Scanner;

public class númerosSuccessióGeomètrica {

    static void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n = input.nextInt();
        int p=1;

        for (int i=0; i<n;  i++){

            System.out.println("2 elevat a "+i+ " és " +p);
            p = 2 * p;
        }

    }
}
