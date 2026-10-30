package sequencials;

import java.util.Scanner;

public class ConversioCaF {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("C: ");
        int C = input.nextInt();
        int F = (C*9/5) + 32;
        System.out.println("Són: "+F);
    }
}
