package intermedios;

import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner tecladp = new Scanner(System.in);
        String[] nombres = new String[5];
        int[] separación = new int[nombres.length];
        String[] SegundaLetra = new String[nombres.length];
        String[] PrimeraLetra = new String[nombres.length];
        System.out.println("Introduce un nombre y su primer apellido");
        for (int i = 0; i < nombres.length; i++) {
            nombres[i] = tecladp.nextLine();
            separación[i] = nombres[i].indexOf(" ");
            SegundaLetra[i] = nombres[i].substring(separación[i]+1 , separación[i]+2);
            PrimeraLetra[i] = nombres[i].substring(0,1);
        }
        for (int i = 0; i < nombres.length; i++) {
            System.out.print(nombres[i] + " -> " + PrimeraLetra[i].toUpperCase() + "." + SegundaLetra[i].toUpperCase() + ".");
            if (i < nombres.length-1){
                System.out.print(" , ");
            }
        }
    }
}