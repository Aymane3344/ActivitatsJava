package Arrayss;

public class FuncionsArrays {
    static void main() {
        ExemplesArrays.imprimirArrays(numsENtre(1,6));
        System.out.println();
        int[] copia= numsENtre(1,8);
        ExemplesArrays.imprimirArrays(copia);
        System.out.println();
        ExemplesArrays.imprimirArrays(revesArray(copia));
        System.out.println();

    }
    public static int[] numsENtre(int a, int b){
        int[] array= new int[b-a+1]; //1)Crear array llargada adequada
        for(int i=0; i<array.length; i++){//2) Emplenar caselles
            array[i]=a+i;//3) retorna l'array
        }
        return array;
    }
    public static int[] copiaArray(int[] nums){
        int[] array= new int[nums.length];
        for(int i=0; i<array.length; i++){
            array[i]=nums[i];
        }
        return array;
    }
    public static int[] revesArray(int[] nums){
        int[] array=new int[nums.length];
        for (int i=0;i<array.length;i++){
            array[i]=nums[nums.length-1-i];
        }
        return array;
    }
    public static int[] arrayEntreAiB(int[] nums, int a, int b){
        int[] array= new int[b-a+1];
        for(int i=0; i<array.length; i++){
            array[i]=array[a+i];;
        }
        return array;
    }
}
