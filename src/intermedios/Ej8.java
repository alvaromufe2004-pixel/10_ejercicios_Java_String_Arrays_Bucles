package intermedios;

import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner fornicador = new Scanner(System.in);
        String[] palabras = new String[4];
        int contador = 0;
        int k = 0;
        int contador_reps = 1;
        int bucle = 0;
        int existente = 0;
        int i = 0;
        System.out.println("Introduce " + palabras.length + " palabras");
        do {
            if (bucle == 0){
                for (i = 0; i < palabras.length; i++){
                    palabras[i] = fornicador.nextLine();
                }
                i=0;
            }
            while (contador < palabras.length) {
                if (palabras[i].equalsIgnoreCase(palabras[k])) {
                    contador_reps++;
                    existente++;
                }
                k++;
                contador++;
                if(existente == 1){
                    System.out.print(palabras[bucle] + " " + contador_reps);
                }
            }
            bucle++;
            contador_reps = 1;
            contador = 0;
            i++;
        } while (bucle <= palabras.length);
    }
}

