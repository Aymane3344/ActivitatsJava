package Bucles;

public class Imprimirde100a1 {
    static void main() {

        // For

        for(int i=100; i>=1; i=i-1){
            System.out.print(i + "\n");
        }
        System.out.println();
        // While
        int i = 100;
        while(i>=1){
            System.out.print(i + ", ");
            i = i -1;
        }
        System.out.println();
        // Do-While
        int j = 100;
        do {
            System.out.print(j + ", ");
            j = j-1;
        }while(j>=1);
    }
}
