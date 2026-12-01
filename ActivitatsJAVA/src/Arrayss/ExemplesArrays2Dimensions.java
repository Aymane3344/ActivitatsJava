package Arrayss;

public class ExemplesArrays2Dimensions {

    static void main() {
        float[][] notes = {
                {6.5f,       8,         7},
                {7.6f,      7.5f,       6.5f},
                {8, 5,       6.5f,       9}
        };
        //Imprimir array 2d per files
        imprimirArray2DFiles(notes);
        System.out.println();
        //Imprimir array 2d per columnes
       imprimirArray2DColumnes(notes);
        //Imprimir diagonal 2d per columnes
       imprimirDiagonalArrays2D(notes);
        //Imprimir diagonal Des 2d per columnes
       imprimirDescDiagonalArrays2D(notes);

    }
    public static void imprimirArray2DFiles(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]:\t ", i);
            for (int j = 0; j < array[0].length; j++) {
                System.out.printf("%d \t", array[i][j]);
            }
            System.out.println();
        }
    }


    public static void imprimirArray2DFiles(float[][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]:\t ", i);
            for (int j = 0; j < array[0].length; j++) {
                System.out.printf("%f \t", array[i][j]);
            }
            System.out.println();
        }
    }
    public static void imprimirArray2DColumnes(float[][] array){
        for (int j = 0; j < array[0].length; j++) {
            System.out.printf("[%d]:\t ", j);
            for (int i = 0; i < array.length; i++) {
                System.out.printf("%f \t", array[i][j]);
            }
            System.out.println();
        }
    }
    public static void imprimirDiagonalArrays2D(float[][] array){
        for (int i=0; i<array.length;i++){
            System.out.printf("%f\t",array[i][i]);
        }
    }
    public static void imprimirDescDiagonalArrays2D(float[][] array){
        for (int i=0; i>array.length;i--){
            System.out.printf("%f\t",array[i][i]);
        }
    }
}


