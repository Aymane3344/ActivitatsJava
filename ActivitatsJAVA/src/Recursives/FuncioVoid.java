package Recursives;

import java.util.Scanner;

public class FuncioVoid {
    static void main() {
        Boom(10);
    }

    public static void Boom(int n) {
        if (n == 0) {
            System.out.print("BOOOOOOOOOOM!!!!!!");
        }
        else {
            System.out.print(n+", ");
            Boom(n-1);

        }
    }
}