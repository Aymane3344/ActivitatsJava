package Strings;

import java.util.Scanner;

public class ParaulaCapicua {

    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("STRING: ");
        String s = input.next();

        boolean Capicua = true;

        for (int i=0; i<s.length()/2; i++){
            if(s.charAt(i)!=s.charAt(s.length()-1-i)){
                Capicua = false;
            }
        }

        System.out.printf("CAPICUA: " + Capicua);
    }
}
