package Strings;

import java.util.Scanner;

public class VerificarEmail {

    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("EMAIL: ");
        String email = input.next();

        int PosAt = email.indexOf('@');
        int PosDot = email.indexOf('.');
        int llarg = email.length();

        int nom= PosAt;
        int domini = PosDot - PosAt -1;
        int extensio = llarg - PosDot -1;

        char lletra1 = email.charAt(0);

        if (PosAt!= -1 &&
        PosDot != -1 &&
        nom>=3 &&
        domini>=3 &&
                (extensio==2 || extensio==3) &&
        Character.isLetter((lletra1))){
            System.out.println("Email vàlid.");
        }
        else {
            System.out.println("Email no vàlid.");
        }
    }
}
