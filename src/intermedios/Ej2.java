package intermedios;

import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] array = new String[6];
        for (int i = 0; i <= array.length; i++){
            array[i] = teclado.nextLine();
        }
        String nombre = teclado.nextLine();
        for (int i = 0; i <= array.length; i++){
            if (array[i].equalsIgnoreCase(nombre)){
                System.out.println(nombre);
            }
        }
    }
}
