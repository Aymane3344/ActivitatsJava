package Strings;

public class MeuString {

    static void main() {

        String nom = "Ayman";
        System.out.println(nom);

        int a = nom.length(); //4
        int poY; nom.indexOf('y'); //1
        int posZ = nom.indexOf('z'); //-1
        int darerrerA = nom.lastIndexOf('a');//

        char prirmeralletra = nom.charAt(0);
        char darreralletra = nom.charAt(nom.length()-1);

        String part1 = nom.substring(2);
        String part2 = nom.substring(1,3);
        String junts = "Alumne" + nom;
        String junts2 = nom.concat("Alumne");
        String estat = "Alumne";
        String junt3 = nom.concat(estat);
        String nomMaj = nom.toUpperCase();
        String nomMin = nom.toLowerCase();
        String nomreplace = nom.replace('A', 'B');

        Boolean començaA = nom.startsWith("A");
        Boolean començaa = nom.startsWith("a");
        Boolean acabaN = nom.endsWith("N");
        Boolean acaban = nom.endsWith("n");
        Boolean acabMan = nom.endsWith("man");


    }

}
