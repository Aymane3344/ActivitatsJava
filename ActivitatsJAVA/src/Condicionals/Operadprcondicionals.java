package Condicionals;

import java.util.Scanner;

public class Operadprcondicionals {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.println("Edat:");
        int edat= input.nextInt();
        String m=(edat>=18)? "Major d'edat" : "Menor d'edat";
        System.out.println(m);

    }
}
