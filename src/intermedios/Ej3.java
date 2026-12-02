package intermedios;

import java.util.Locale;
import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] array = {"Juan","Manu","Natanael","Nico", "Jaime", "Álvaro", "Miguel", "Hugo"};
        int contador = 0;
        System.out.println("Que buscamos?");
        String busqueda = teclado.nextLine();
        for (int i = 0; i < array.length; i++){
            array[i] = array[i].toLowerCase();
            if (array[i].startsWith(busqueda.toLowerCase())){
                System.out.println(array[i]);
                contador++;
                System.out.println(contador);
            }
        }
    }
}
