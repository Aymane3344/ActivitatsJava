package Arrayss;

public class FuncionsArrays4 {
    static void main() {
        int[][] a = {
                {2, 4, 6, 1},
                {5, 8, 0, 9},
                {0, 5, 6, 1}
        };
        int[][] b = {
                {3, 4, 6, 1},
                {2, 5, 0, 8},
                {5, 0, 6, 2}
        };
        int[][] suma = sumanArrays2D(a, b);
        ExemplesArrays2Dimensions.imprimirArray2DFiles(suma);
        System.out.println();
        ExemplesArrays2Dimensions.imprimirArray2DFiles(producteEscalar(2, b));
        System.out.println();
        System.out.print(maximArray2D(a));
        System.out.println();
        System.out.println(sonIguals(a,b));
        System.out.println();
        imprimirPosicions(a,2,5);
        System.out.println();
        ExemplesArrays2Dimensions.imprimirArray2DFiles(ArrayIdentitat(2));

    }
    public static int[][] sumanArrays2D(int[][] a, int[][] b) {
        int[][] array = new int[a.length][a[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                array[i][j] = a[i][j] + b[i][j];
            }
        }
        return array;
    }
    public static int[][] producteEscalar(int k, int[][] a) {
        int[][] array = new int[a.length][a[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                array[i][j] = k * a[i][j];
            }
        }
        return array;
    }
    public static boolean sonIguals(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) {
            return false;
        } else {
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[0].length; j++) {
                    if (a[i][j] != b[i][j]) {
                        return false;

                    }
                }
            }
        }
        return false;
    }
    public static int maximArray2D(int[][] a){
        int maxim = a[0][0];
        for(int i=0; i<a.length; i++){
            for(int j=0; j<a[0].length; j++){
                if(a[i][j]>maxim) {
                    maxim = a[i][j];
                }
            }
        }
        return maxim;
    }
    public static void imprimirPosicions(int [][]array,int a, int b){
        for (int i=0; i<array.length; i++){
            for (int j=0; j<array[0].length;j++){
                if (array[i][j]>=a || array[i][j]<=b){
                    System.out.printf("[%d][%d]: %d.%n",i,j,array[i][j]);
                }
            }
        }
    }
    public static int[][] ArrayIdentitat(int n){
        int [][] array=new int[n][n];
        for (int i=0; i<array.length; i++){
            for (int j=0; j<array[0].length;j++){
                array[i][i]=1;
            }
        }
        return array;
    }
}