package Condicionals;

import java.util.Scanner;

public class Porterdiscoteca {
    static void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("Edat: ");
        int edat= input.nextInt();
        String m =(edat>=18)? "Benvinguts al Pub Coco-Loco" : "No està permesa l’entrada a menors d’edat";
        System.out.println(m);


        }
    }
