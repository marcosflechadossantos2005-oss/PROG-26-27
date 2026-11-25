package ud3.ejercicios;

import java.util.Arrays;

/** @author Flecha */
public class InsertarOrden {
    public static void main(String[] args) {
        int[] t = { 1, 3, 5, 6, 8, 10 };
        int valor = 4;

        System.out.println(Arrays.toString(insertarOrdenado(t, valor)));
    }

    static int[] insertarOrdenado(int[] t, int valor) {
        int[] tAux = new int[t.length + 1];

        for (int i = 0; i < tAux.length; i++) {
            tAux[i] = t[i];
        }
        tAux[tAux.length - 1] = valor;
        Arrays.sort(tAux);

        return tAux;
    }
}
