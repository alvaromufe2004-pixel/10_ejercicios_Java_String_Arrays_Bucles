package basicos;

import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        String palabra = teclado.nextLine();
        System.out.println(palabra.length());
        System.out.println(palabra.charAt(0));
        System.out.println(palabra.charAt(palabra.length()-1));
    }
}
