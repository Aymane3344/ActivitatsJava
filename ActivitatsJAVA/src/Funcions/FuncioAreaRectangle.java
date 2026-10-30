package Funcions;

import java.util.Scanner;

public class FuncioAreaRectangle {

    static void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();

        System.out.printf("L'area del rectangle és: %d", AreaRECtangle(a,b));
    }

    public static int AreaRECtangle(int a, int b){
        return a *b;
    }
}
