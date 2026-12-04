package ud3.ejercicios.arrays;

import java.util.Arrays;

/** @author Flecha */
public class FusiónTablas {
    public static void main(String[] args) {
        int[] t1 = {1, 3, 5, 7, 9};
        int[] t2 = {2, 4, 6, 8, 10};

        System.out.println(Arrays.toString(fusionOrdenada(t1, t2)));
    }

    public static int[] fusionOrdenada(int[] t1, int[] t2) {
        int[] t3 = new int[t1.length + t2.length];
        int contador = 0;

        for (int i = 0; i < t1.length; i++) {
            t3[i] = t1[i];
        }

        for (int i = t1.length; i < t3.length; i++) {
            t3[i] = t2[contador];
            contador++;
        }

        Arrays.sort(t3);
        return t3;
    }
}
