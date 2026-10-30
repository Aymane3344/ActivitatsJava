package Recursives;

import java.util.Scanner;

public class GiraParaula {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.printf("%s al revés és: %s", "hola", girar("hola"));
    }

    public static String girar(String p){
        if (p.length()==1){
            return p;
        }
        else {
            char primera=p.charAt(0);
            String subparaula = p.substring(1);
            return girar(subparaula)+primera;
        }
    }
}
