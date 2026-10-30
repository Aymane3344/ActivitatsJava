package sequencials;

import java.util.Scanner;

import static java.lang.Math.PI;

public class AreaCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Escribe el radi:");
        int radi = input.nextByte();
        System.out.print("el area es:");
                double area = (radi * radi/PI);
        System.out.println(area);
    }
}
