package basicos;

import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner co = new Scanner(System.in);
        String correo = co.nextLine();
        int arroba = correo.indexOf("@");
        System.out.println(correo.substring(0, arroba));
        System.out.println(correo.substring(arroba));
    }
}
