package Funcions;

public class FuncioPasparametres2 {

    static void main() {
        String s = "Aymane";
        System.out.printf("s (main 1): "+s);
        majuscules(s);
        System.out.println("S (main 2): "+s);
    }

    public static void majuscules(String s){
        System.out.println("s (funció 1): "+s);
        s= s.toLowerCase();
        System.out.println("S (funció 2): "+s);
    }
}
