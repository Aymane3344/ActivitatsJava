package Strings;

import java.util.Scanner;

public class PasswordsIguals2 {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Password 1: ");
        String p1 = input.next();

        System.out.print("Password 2: ");
        String p2 = input.next();

        boolean iguals = true;

        if (p1.length()!=p2.length()){
           iguals = false;

        }
        else{
            for (int i=0; i<p1.length(); i++){
                if (p1.charAt(i)!=p2.charAt(i)){
                    iguals = false;
                }
            }
        }
        System.out.println("Paswwords iguals: " + iguals);
    }
    }




