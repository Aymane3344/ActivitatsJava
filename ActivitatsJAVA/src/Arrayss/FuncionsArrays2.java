package Arrayss;

public class FuncionsArrays2 {

    static void main() {
        int[] a={4,9,6,3};
        int[] b={9,1,3,5};
        ordenarArrayAsc(a);
        ExemplesArrays.imprimirArrays(a);
        System.out.printf("Són iguals els arrays? %b", SonIguals(a, b));
        System.out.println();
        ExemplesArrays.imprimirArrays(sumaArrays(a, b));
        System.out.println();
        ExemplesArrays.imprimirArrays(JuntarArrays(a, b));
        System.out.println();
        ExemplesArrays.imprimirArrays(ZippearArrays(a,b));
        System.out.println();
    }
    public static boolean SonIguals(int[] a, int[] b){
        if (a.length!= b.length){
            return false;
        }
        else{
            for (int i=0; i<a.length; i++){
                if (a[i]!=b[i]){

                }
            }
            return true;
        }
    }
    public static int[] sumaArrays(int[]a, int[]b){
        int[] array= new int[a.length];
        for (int i=0; i<a.length; i++){
            array[i]= a[i]+b[i];
        }
        return array;
    }
    public static int[] JuntarArrays(int [] a,int [] b){
        int[] array= new int[a.length+b.length];
        for (int i=0; i<array.length; i++){
           if (i<a.length){
               array[i]=a[i];
           }
           else {
               array[i]= b[i-a.length];
           }
        }
        return array;
    }
    public static int[] ZippearArrays(int [] a,int [] b){
        int[] array= new int[a.length+b.length];
        for (int i=0; i<array.length; i++){
            if (i % 2 == 0){
                array[i]=a[i/2];
            }
            else {
                array[i]=b[i/2];

            }
        }
        return array;

    }
    public static void ordenarArrayAsc(int [] a){
        boolean canvis;
        do {
            canvis = false;
            for (int i=0; i<a.length-1; i++){
                if(a[i]>a[i+1]){
                    int temp=a[i];
                    a[i]=a[i+1];
                    a[i+1]= temp;
                    canvis= true;
                }
            }
        }  while (canvis);
    }
}

