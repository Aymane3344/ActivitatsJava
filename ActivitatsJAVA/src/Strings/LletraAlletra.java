package Strings;

import java.util.Scanner;

public class LletraAlletra {

    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("STRING: ");
        String s= input.next();

        System.out.println("STRING:"+ s);

        System.out.println("Lletra Per Lletra:");

        for (int i=0; i<s.length(); i++){
            System.out.println(s.charAt(i));

        }
        System.out.println("Lletra Per Lletra(al reves):");
        for (int i=s.length()-1; i>=0; i--){
            System.out.println(s.charAt(i));

        }
    }


















}




