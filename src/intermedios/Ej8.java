package intermedios;

import java.util.Scanner;


public class Ej8 {
    public static void main(String[] args) {
        Scanner fuente_alamo = new Scanner(System.in);
        String[] palabras = new String[8];
        System.out.println("Introduce " + palabras.length + " palabras");
        for (int i = 0; i < palabras.length; i++){
            palabras[i] = fuente_alamo.nextLine();
            i++;
        }
        int i = 0;
        while (i < palabras.length) {
            boolean yaVista = false;
            int k = 0;
            while (k < i) {
                if (palabras[i].equalsIgnoreCase(palabras[k])) {
                    yaVista = true;
                }
                k++;
            }
            if (!yaVista) {
                int veces = 0;
                k = i;
                while (k < palabras.length) {
                    if (palabras[i].equalsIgnoreCase(palabras[k])) {
                        veces++;
                    }
                    k++;
                }
                if (veces > 1) {
                    System.out.println(palabras[i] + ": " + veces);
                }
            }
            i++;
        }
    }
}