package basicos;

import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        String nombre = teclado.nextLine();
        String nombre_noSpacios = nombre.trim();
        System.out.println(nombre_noSpacios.toLowerCase());
        System.out.println(nombre_noSpacios.toUpperCase());
    }
}
