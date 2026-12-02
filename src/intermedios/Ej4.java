package intermedios;

import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        System.out.println("Introduce siete palabra");
        String[] SieteEnanitos = new String[7];
        for (int i = 0; i < SieteEnanitos.length; i++) {
            SieteEnanitos[i] = ss.nextLine();
        }
        String campeon = SieteEnanitos[0];
        int acumulador = 0;
        for (int i = 0; i < SieteEnanitos.length; i++) {
            if (campeon.length() < SieteEnanitos[i].length()) {
                campeon = SieteEnanitos[i];
            }
            acumulador += SieteEnanitos[i].length();
        }
            System.out.println("La palabra mas larga es: " + campeon);
            System.out.println("La media de letras es " + acumulador / SieteEnanitos.length);
        }
    }

