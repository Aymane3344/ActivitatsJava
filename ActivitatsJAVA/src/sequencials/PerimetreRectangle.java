package sequencials;

import java.util.Scanner;

import static java.lang.Math.PI;

public class PerimetreRectangle{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Escribe el costa A:");
        int A = input.nextByte();
        System.out.print("Escribe el costa B:");
        int B = input.nextByte();
        System.out.print("el perímetre es:");
        int perímetre = (2 * A + 2 * B);
        System.out.println(perímetre);
    }
}
