package Funcions;

public class FuncionsambReturn {
    static void main() {
        int resultat = SumaDosNumeros(10,7);
        System.out.println("La suma és: "+ resultat);
        float Preu = afegirIVA(100);
        System.out.println("Preu amb IVA: "+ Preu);
        float Preu2 = afegirIVA2(100, 17);
        System.out.println("Preu amb IVA(17%): " +Preu2);
        boolean Parell = esParell(8);
        System.out.println(Parell);
        String maj = enMajuscules("Aymane");
        System.out.println(maj);

    }
    public static int SumaDosNumeros(int a, int b){
     int s = a+b;
     return s;
    }

    public static float afegirIVA(float p){
        float piva= p*1.21f;
        return piva;
    }
    public static float afegirIVA2(float p,float iva){
        float piva = p*(1+iva/100);
        return piva;
    }
    public static boolean esParell(int n){
        if (n%2==0){
            return true;
        }
        else {
            return false;
        }
    }
    public  static String enMajuscules(String s){
        return s.toUpperCase();
    }


}
