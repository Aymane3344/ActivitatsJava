package Condicionals;

import java.util.Scanner;

public class NotaPonderada {

    static void main() {

        Scanner input = new Scanner(System.in);

        System.out.print("Nota 1r trimestre:");
        float n1 = input.nextFloat();

        System.out.print("Nota 2n trimestre:");
        float n2 = input.nextFloat();

        System.out.print("Nota 3r trimestre:");
        float n3 = input.nextFloat();

        double notafINAL = 0.2 *n1 + 0.3 *n2 + 0.5*n3;

        System.out.print("Nota fINAL:" +notafINAL);


    }
}
