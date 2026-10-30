package Bucles;

import java.util.Scanner;

public class númerosSuccessióAritmètica {

    static void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n = input.nextInt();

        for(int i=0; i<n; i++){
            System.out.println("X"+i+ ":" +(2*i -1));
        }
    }
}
