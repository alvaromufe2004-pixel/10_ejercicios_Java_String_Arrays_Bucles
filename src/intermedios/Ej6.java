package intermedios;

import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner wismichu = new Scanner(System.in);
        String[] array = new String[5];
        for(int i = 0; i < array.length; i++){
            array[i] = wismichu.nextLine();
        }
        char[] vocales = {'a','e','i','o','u'};
        int[] numero_vocales = new int[array.length];
        for(int i = 0; i < array.length; i++){
            for (int k = 0; k < array[i].length(); k++){
                for (int c = 0; c < array[i].length(); c++){
                    if (array[i].charAt(k) == vocales[c]){
                        numero_vocales[i] += 1;
                }
                }
            }
        }
    }
}
