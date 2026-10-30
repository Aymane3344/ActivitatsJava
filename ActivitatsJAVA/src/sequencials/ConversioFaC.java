package sequencials;

import java.util.Scanner;

public class ConversioFaC {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("F: ");
        int F = input.nextInt();
        int C =(F - 32) *5/9;
        System.out.println("Són: "+C);
    }
}
