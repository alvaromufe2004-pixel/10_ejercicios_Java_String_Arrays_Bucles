package intermedios;

import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        String[] respuestas = new String[8];
        int contadorSi = 0;
        int contadorNo = 0;
        int contadorOtro = 0;
        System.out.println("Introduzca 8 respuestas");
        for (int i = 0; i < respuestas.length; i++){
            respuestas[i] = ss.nextLine();
            respuestas[i] = respuestas[i].trim();
            if (respuestas[i].equalsIgnoreCase("si")){
                contadorSi++;
            }else if(respuestas[i].equalsIgnoreCase("no")){
                contadorNo++;
            } else {
                contadorOtro++;
            }
        }
        System.out.println("Numero de si: " + contadorSi + " Numero de no: " + contadorNo + " Otros: " + contadorOtro );
        for (int i = 0; i < respuestas.length; i++){
            System.out.print(respuestas[i]+" ");
        }
    }
}
