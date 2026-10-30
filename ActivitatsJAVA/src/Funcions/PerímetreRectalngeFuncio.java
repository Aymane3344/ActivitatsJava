package Funcions;

public class PerímetreRectalngeFuncio {

    static void main() {
        int PerímetreRec = Perímtre(5,6);
        System.out.println("El perimetre del rectange és: "+PerímetreRec);
        
    }

    public static int Perímtre (int a, int b){
        int p = 2*a+2*b;
        return p;
    }
}
