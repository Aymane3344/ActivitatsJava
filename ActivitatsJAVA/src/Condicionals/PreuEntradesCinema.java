package Condicionals;

import java.util.Scanner;

public class PreuEntradesCinema {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("NumE: ");
        int NumeE = input.nextInt();
        if (NumeE<5){
            int Preu= NumeE*5;
            System.out.println("El preu de la entrada és:"+Preu );
        }
        else if (NumeE>=5 && NumeE<=9){
            int Preu = NumeE*4;
            System.out.println("El preu de la entrada és:"+Preu );
        }
        else{
            int Preu = NumeE*3;
            System.out.println("El preu de la entrada és:"+Preu );
        }

    }
}
