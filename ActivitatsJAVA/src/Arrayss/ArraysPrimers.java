package Arrayss;

public class ArraysPrimers {
    static void main() {
    }
    public static int[] Primers(int quants){
        int[] array= new int[quants];
        int n=2;
        int trobats =0;
        while(trobats<quants){
            while (!esPrimer(n)){
                n++;
            }
            array[trobats]=1;
            trobats++;
        }
        return array;
    }
    public static boolean esPrimer(int n){
        int x= n-1;
        while (n%x!=0){
            x--;
        }
        return (x==1);
    }

}
