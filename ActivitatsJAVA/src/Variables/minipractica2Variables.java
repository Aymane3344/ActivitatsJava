package Variables;

import java.util.Scanner;

public class minipractica2Variables {

    static Scanner input = new Scanner(System.in);

    static void main() {

        System.out.print("Com et devin?");
        String Nom = input.next();
        System.out.print("Quina Edat tens?");
        int Edat = Integer.parseInt(input.next());
        System.out.print("Quina altura tens?");
        float Altura = Float.parseFloat(input.next());
        System.out.print("Quin grup ets?");
        char Grup = (char) Float.parseFloat(input.next());
        System.out.print("Ets major de edat ?");
        char MajorEdat = (char) Float.parseFloat(input.next());


        System.out.print("Nom:"+ Nom + ", tenc "+ Edat + " anys" + "\nmedeixo "+ Altura+ " cm" +
                "\t\tGrup de calse:" + Grup + "\n\nNo soc major d'edat" + MajorEdat);
    }

}
