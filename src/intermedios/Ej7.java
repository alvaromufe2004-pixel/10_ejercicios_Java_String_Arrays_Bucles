package intermedios;

import java.util.Scanner;

public class Ej7 {
    private static String dominio;

    public static void main(String[] args) {
        Scanner rocio = new Scanner(System.in);
        String[] direcciones = new String[3];
        System.out.println("Introuce 3 direcciones");
        String probatorio = "";
        int contador = 0;
        int i = 0;
        do {
            probatorio = rocio.nextLine();
            if (probatorio.contains("@")) {
                direcciones[i] = probatorio;
                i++;
            }
        }while (i < direcciones.length);
        System.out.println("Introduzca un dominio");
        String dominio = rocio.nextLine().toLowerCase();
        for (int k = 0; k < direcciones.length; k++) {
            if (direcciones[k].toLowerCase().endsWith(dominio)) {
                contador++;
                }
            }
        System.out.println(contador + " coincidencias para" + dominio);
        }
    }
