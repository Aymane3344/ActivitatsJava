package Funcions;

public class PasParametresFuncio {
    static void main() {
        int n=5;
        System.out.println(("N(main 1): " +n));
        SumaUN(n);
        System.out.println(("N(main 2): " +n));

    }


    public static void SumaUN(int n){
        System.out.println(("N (funció 1): " +n));
        n= n+1;
        System.out.println(("N (funcio 2q): " +n));
    }
}
