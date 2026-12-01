package TresEnRaya;

import java.util.Scanner;

public class TresEnRatllaM9 {   //mostrar les posesions del tauler, com les coordenades.


    public enum VALOR {BUIDA, CERCLE, CREU};
    public static VALOR[][] tauler;

    public enum RESULTAT {EN_JOC, GUANYADOR_A, GUANYADOR_B, EMPAT};
    public static RESULTAT resultat;

    public enum TORN {JUGADOR_A, JUGADOR_B};
    public static TORN torn;
    public static String nomA;
    public static String nomB;
    public static int numTirades;

    public static void main(String[] args) {
        System.out.print("====TRES EN RATLLA==== "); //Benvinguda al joc
        Scanner input = new Scanner(System.in);

        System.out.println();

        int DIMENSIO = -1;

        do {
            System.out.print("Dimensio del tauler [2 - 6]: ");
            DIMENSIO = input.nextInt();
            if(DIMENSIO<2 || DIMENSIO>6){
                System.out.println("Valor de dimensió incorrecte. Repeteix.");
            }
        } while(DIMENSIO <2 || DIMENSIO >6);

        System.out.print("Nom jugador A: ");
        nomA= input.next();
        System.out.print("Nom jugador B: ");
        nomB= input.next();

        inicialitzaPartida(DIMENSIO);
        mostrarTauler(tauler);
        while(!partidaAcabada()){
            ferTirada(input, torn, tauler, DIMENSIO);
            mostrarTauler(tauler);
            resultat = comprovaResultat(tauler);
            torn = canviarTorn(torn);
        }
        mostrarResultat(resultat);
    }

    public static void inicialitzaPartida(int DIMENSIO){
        tauler = new VALOR[DIMENSIO][DIMENSIO];
        for(int i=0; i<tauler.length; i++){
            for(int j=0; j<tauler[0].length; j++){
                tauler[i][j] = VALOR.BUIDA;
            }
        }
        resultat = RESULTAT.EN_JOC;
        torn =  (Math.random()<0.5)? TORN.JUGADOR_A: TORN.JUGADOR_B; // Utilitzo Math.random que genera un numero alatzar entre 0.1 fins 0.9999.;
        numTirades = 0;
    }

    public static void mostrarTauler(VALOR[][] t){
        char [] tauler={' ','\u2B24','\u2715'}; //Array per tauler(BUIDA,CREU,CIRCLE)

        System.out.print("   ");
        for(int j=0; j<t[0].length; j++) {
            System.out.print(j + ":");
        }
        System.out.println();


        for(int i=0; i<t.length; i++){
            System.out.print(i + ":");
            for(int j=0; j<t[0].length; j++){
                System.out.print("|");
                switch(t[i][j]){
                    case BUIDA : System.out.print(tauler[0]); break;
                    case CERCLE: System.out.print(tauler[1]); break;
                    case CREU: System.out.print(tauler[2]); break;
                }
                if(j == t[0].length-1){
                    System.out.print("|");
                }
            }
            System.out.println();

        }
    }

    public static boolean partidaAcabada(){
        return (numTirades == tauler.length * tauler.length ||
                resultat != RESULTAT.EN_JOC);
    }

    public static void ferTirada(Scanner input, TORN torn, VALOR[][] t, int DIMENSIO){
        int[] posesio=new int[2]; //Array per substituir les 2 posicions f,c
        System.out.println("JUGADOR: " + (torn== TORN.JUGADOR_A? nomA:nomB));
        do {
            posesio[0]= demanar("Indica la fila: ", input);
            posesio[1] = demanar("Indica la Columna: ", input);
        } while(!tiradaValida(posesio, tauler));

        tauler[posesio[0]][posesio[1]] = (torn== TORN.JUGADOR_A)? VALOR.CREU : VALOR.CERCLE;
        numTirades++;
    }

    public static int demanar(String missatge, Scanner input){
        System.out.print(missatge);
        return input.nextInt();
    }

    public static boolean tiradaValida(int []posesio, VALOR[][] t){
        return (posesio[0]>=0 && posesio[0]<t.length &&
                posesio[1]>=0 && posesio[1]<t.length &&
                t[posesio[0]][posesio[1]]== VALOR.BUIDA);
    }

    public static RESULTAT comprovaResultat(VALOR[][] t){

        boolean guanyaF = false;
        for(int f=0; f<t.length; f++) {
            boolean b = true;
            for(int c=0; c<t.length-1; c++) {
                b = b && (t[f][c] == t[f][c+1] &&
                        t[f][c] != VALOR.BUIDA);
            }
            guanyaF = b || guanyaF;
        }

        boolean guanyaC = false;
        for(int c=0; c<t.length; c++) {
            boolean b = true;
            for(int f=0; f<t.length-1; f++){
                b = b && (t[f][c] == t[f+1][c] &&
                        t[f][c] != VALOR.BUIDA);
            }
            guanyaC = b || guanyaC;
        }

        boolean bDD = true;
        for(int i=0; i<t.length; i++){
            bDD = bDD && (t[i][i] == t[0][0] && t[i][i] != VALOR.BUIDA);
        }
        boolean guanyaDD = bDD;

        boolean bDA = true;
        for(int c=0, f = t.length-1; c<t.length; c++, f--){
            bDA = bDA && (t[f][c]==t[f-1][c+1] && t[f][c] != VALOR.BUIDA);
        }
        boolean guanyaDA = bDA;

        if(guanyaF || guanyaC || guanyaDD || guanyaDA) {
            return (torn== TORN.JUGADOR_A) ? RESULTAT.GUANYADOR_A : RESULTAT.GUANYADOR_B;
        }
        else if(numTirades == tauler.length * tauler.length){
            return RESULTAT.EMPAT;
        }
        else {
            return RESULTAT.EN_JOC;
        }
    }

    public static TORN canviarTorn(TORN torn){
        if(torn == TORN.JUGADOR_A) {
            return TORN.JUGADOR_B;
        }
        else {
            return TORN.JUGADOR_A;
        }
    }

    public static void mostrarResultat(RESULTAT r){
        String[] resultats={  //Array per guardar els possibles resultats
                "La partida acaba en EMPAT.",
                "El guanyador de la partida és "+nomA,
                "El guanyador de la partida és "+nomB};
        if(r == RESULTAT.EMPAT){
            System.out.println(resultats[0]);
        }
        else if(r== RESULTAT.GUANYADOR_A){
            System.out.println(resultats[1]);
        }
        else if(r== RESULTAT.GUANYADOR_B){
            System.out.println(resultats[2]);
        }
        System.out.println("La partida ha durat un total de " + numTirades + " tirades."); //numero total de tirades finals

    }
}