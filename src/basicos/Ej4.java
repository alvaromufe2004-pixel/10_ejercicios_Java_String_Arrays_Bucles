package basicos;

import java.util.Scanner;

public class Ej4 {
    public static void main (String[] args) {
        Scanner teclado = new Scanner(System.in);
        String contraseña = teclado.nextLine();
        String contraseña_correcta = "java";
        if (contraseña.equals(contraseña_correcta)) {
            System.out.println("Exacta");
        } else {
            if (contraseña.equalsIgnoreCase("java")) {
                System.out.println("Casi");
            } else {
                System.out.println("Incorrecta");
            }
        }
    }
}
