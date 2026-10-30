package Funcions;

import static java.lang.Math.PI;



public class AreaCircleFuncio {

    static void main() {

        double areaCircle = AreaCircle(3);
        System.out.println("L'àrea del circle és: "+ areaCircle);
    }

    public static float AreaCircle (float radi){
        double area = (radi * radi/PI);
        return (float) area;
    }
}
