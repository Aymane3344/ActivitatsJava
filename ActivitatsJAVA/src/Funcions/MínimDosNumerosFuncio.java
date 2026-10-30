package Funcions;

public class MínimDosNumerosFuncio {
    static void main() {
        int MinimDOsNUMEROS = MinimDosNumeros(6,7);

    }

    public static int MinimDosNumeros (int a, int b){
        if (a < b) {
            System.out.println("Mínim: " + a);
        } else {
            System.out.println("Mínim: " + b);
        }
        return a;
    }
}
