package ud3.ejercicios.arrays;

import java.util.Random;
import java.util.Scanner;

/** @author Flecha */
public class CamaraSecreta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Especifica la longitud de la clave: ");
        int longitud = sc.nextInt();


    }

    static int[] generarClave(int longitud) {
        int[] clave = new int[longitud];
        
        Random rnd = new Random();

        for (int i = 0; i < clave.length; i++) {
            clave[i] = rnd.nextInt(1, 5 + 1);
        }
        
        return clave;
    }
}
