package Funcions;

public class primerFuncio {

    static void main() {
        imprimirNúmeros();
        imprimirNúmerosFins(1000);
        imprimirNúmerosDesdeFins(6,9);

    }
    public static void imprimirNúmeros() {
        for (int i=1; i<=10; i++){
            System.out.println(i);
        }
    }
    public static void imprimirNúmerosFins(int n){
        for (int i=1; i<=n; i++){
            System.out.println(i);
        }

    }
    public static void imprimirNúmerosDesdeFins(int a, int b){
        for (int i=a; i<=b; i++){
            System.out.println(i);
        }

    }
}

