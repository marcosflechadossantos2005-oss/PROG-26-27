package ud3.ejercicios.arrays;

import java.util.Arrays;

/** @author Flecha */
public class Primitiva {
    public static void main(String[] args) {
        int[] apuesta = {1, 4, 3, 6, 5, 2};
        int[] ganadora = {1, 6, 4, 2, 5, 3};

        int aciertos = numAciertos(apuesta, ganadora);

        System.out.println("Has acertado " + aciertos + " números");
    }

    static int numAciertos(int[] apuesta, int[] ganadora) {
        int aciertos = 0;
        Arrays.sort(ganadora);

        for (int i = 0; i < apuesta.length; i++) {
            if (apuesta[i] == ganadora[i]) {
                aciertos++;
            }
        }
        return aciertos;
    }
}
