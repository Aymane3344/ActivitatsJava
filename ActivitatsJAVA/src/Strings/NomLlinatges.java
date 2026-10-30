package Strings;

import java.util.Scanner;

public class NomLlinatges {

    static void main() {

        Scanner input = new Scanner(System.in);

        System.out.print("Nom i llinatges : ");
        String nomLLinatges = input.nextLine();
        //System.out.print(nomLLinatges)

        int posBlanc1 = nomLLinatges.indexOf(' ');
        String nom = nomLLinatges.substring(0, posBlanc1);
        System.out.printf("Nom: %s.%n", nom);

        int posBlanc2 = nomLLinatges.lastIndexOf(' ');
        String llinatge1 = nomLLinatges.substring(posBlanc1+1, posBlanc2);
        System.out.printf("Primer Llinatge: %s.%n", llinatge1);

        String llinatge2=nomLLinatges.substring(posBlanc2+1);
        System.out.printf("Segon Llinatge: %s.%n", llinatge2);



    }
}
