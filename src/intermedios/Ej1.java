package intermedios;

import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner cd = new Scanner(System.in);
        String[] array = new String[5];
        for (int i = 0; i < array.length; i++){
            array[i] = cd.nextLine();
            System.out.println(array[i].toUpperCase() + array[i].length());
        }
    }
}