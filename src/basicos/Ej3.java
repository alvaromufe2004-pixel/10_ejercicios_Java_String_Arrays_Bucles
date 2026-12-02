package basicos;

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String frase = teclado.nextLine();
        String palabra = teclado.nextLine();
        if (frase.contains(palabra)){
            System.out.println("Si, empieza en la posicion " + frase.indexOf(palabra));
        } else {
            System.out.println("No esta");
        }
    }
}
