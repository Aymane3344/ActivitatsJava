package Bucles;

import java.util.Scanner;
import java.util.WeakHashMap;

public class ExempleBreak2 {

    static void main() {

        Scanner input = new Scanner(System.in);
        int total = 0;
        float quants =0;
        float mitjana = 0;
        while (true) {
            System.out.print("Continuar [S/N]: ");
            char resposta = input.next().charAt(0);

            if (resposta == 'S'|| resposta == 's') {
                System.out.print("Número: ");
                int n = input.nextInt();
                total+=n;
                quants++;
                mitjana = total/quants;
            }
            else {
                break;
            }


        }
        System.out.printf("El total és %d. ", total);
        System.out.printf("La mitjana és %f ", mitjana);
    }
}
