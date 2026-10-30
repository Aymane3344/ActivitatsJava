package Arrays;

public class ExemplesArrays {
    static void main() {
        String[] noms = {"Pau", "Ayman", "Toni", "Marcelo"};
        int[] edat = {21, 89, 53,};

        noms[0] = "Pablo";
        edat[0] = 24;
        edat[1] -= 70;

        System.out.printf("%s té %d anys.", noms[1], edat[1]);
        //System.out.print(noms); --> error
        //Imprimir contengut en ordre de l'arrays
        for (int i = 0; i < noms.length; i++) {
            System.out.println(noms[i] + "\t");
        }
        //Imprimir contengut al revès de l'arrays
        for (int i = noms.length - 1; i >= 0; i--) {
            System.out.println(noms[i] + "\t");
        }
        //noms[22] = "Sebas": --> ArraysIndexOutOfBoundException
        imprimirArrays(noms);
        imprimirArrays(edat);
        System.out.println("SUMA:"+sumaArrays(edat));
        System.out.println("Mitjana:"+MitjanaArrays(edat));
        System.out.println("Màxim:"+Màxim(edat));
        System.out.println("Mitjana2:"+MitjanaArrays2(edat));
        System.out.println("Hi ha tots zeros:"+totszeros(edat));
    }
    public static void imprimirArrays(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]: %s%n", i, array[i]);
        }
    }
    public static void imprimirArrays(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("[%d]: %s%n", i, array[i]);
        }
    }
    public static int sumaArrays(int [] array){
        int total=0;
        for (int i=0; i<array.length; i++){
            total+=array[i];
        }
        return total;
    }
    public static float MitjanaArrays(int[] array){
        float total=0;
        for (int i=0; i<array.length; i++){
            total+=array[i];
        }
        return total/array.length;
    }
    public static float MitjanaArrays2(int[] array){
        return sumaArrays(array)/(float)array.length;
    }
    public static int Màxim(int[] array){
        int max= array[0];
        for (int i=1; i<array.length; i++){
            if (array[i]>max){
                max = array[i];
            }
        }
        return max;
    }
    public static boolean totszeros(int[] array){
        for (int i=0; i<array.length; i++){
            if (array[i]!=0){
                return false;
            }
            }
        return true;
        }
    }


