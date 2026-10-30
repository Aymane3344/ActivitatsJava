package Strings;

import java.util.Scanner;

public class PasswordsIguals {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Password 1: ");
        String p1 = input.next();

        System.out.print("Password 2:");
        String p2 = input.next();

        if (p1.equals(p2)){
            System.out.println("Passwords iguals.");

        }
        else{
            System.out.println("Passwods diferents.");
        }
    }
    }




